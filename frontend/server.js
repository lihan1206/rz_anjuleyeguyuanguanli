const { createServer } = require('node:http');
const { stat } = require('node:fs/promises');
const { createReadStream } = require('node:fs');
const { extname, join, resolve } = require('node:path');

const root = resolve('/app/dist');
const backendBase = 'http://backend:8080';

const mimeTypes = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'application/javascript; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.json': 'application/json; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.jpeg': 'image/jpeg',
  '.ico': 'image/x-icon'
};

const server = createServer(async (req, res) => {
  try {
    const url = new URL(req.url || '/', 'http://localhost');
    if (url.pathname.startsWith('/api/')) {
      await proxyApi(req, res, url);
      return;
    }

    const filePath = url.pathname === '/' ? join(root, 'index.html') : join(root, url.pathname);
    const fileExists = await exists(filePath);
    const finalPath = fileExists ? filePath : join(root, 'index.html');
    const type = mimeTypes[extname(finalPath)] || 'text/html; charset=utf-8';
    res.writeHead(200, { 'Content-Type': type, 'Cache-Control': 'no-store' });
    createReadStream(finalPath).pipe(res);
  } catch (error) {
    res.writeHead(500, { 'Content-Type': 'text/plain; charset=utf-8' });
    res.end(`服务器错误: ${error.message}`);
  }
});

async function exists(filePath) {
  try {
    const info = await stat(filePath);
    return info.isFile();
  } catch {
    return false;
  }
}

async function proxyApi(req, res, url) {
  const body = await readRequestBody(req);
  const headers = new Headers();
  for (const [key, value] of Object.entries(req.headers)) {
    if (value && key !== 'host' && key !== 'connection' && key !== 'content-length') {
      headers.set(key, Array.isArray(value) ? value.join(',') : value);
    }
  }
  const response = await fetch(`${backendBase}${url.pathname}${url.search}`, {
    method: req.method,
    headers,
    body: body.length ? body : undefined
  });
  res.writeHead(response.status, Object.fromEntries(response.headers.entries()));
  const buffer = Buffer.from(await response.arrayBuffer());
  res.end(buffer);
}

function readRequestBody(req) {
  return new Promise((resolveBody, rejectBody) => {
    const chunks = [];
    req.on('data', (chunk) => chunks.push(chunk));
    req.on('end', () => resolveBody(Buffer.concat(chunks)));
    req.on('error', rejectBody);
  });
}

server.listen(80, '0.0.0.0', () => {
  process.stdout.write('前端服务已启动，监听端口 80\n');
});
