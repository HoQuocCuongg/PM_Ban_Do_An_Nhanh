const express = require('express');
const router = express.Router();
const checkRole = require('../middlewares/checkRole');
const { getAllUsers } = require('../controllers/userController');
const authMiddleware = require('../middlewares/authMiddleware'); // middleware xác thực JWT

// chỉ admin mới được xem toàn bộ user
router.get('/all', authMiddleware, checkRole('admin'), getAllUsers);

module.exports = router;
