// modal
// script.js
const modal = document.getElementById('modal-overlay');

// 1. 모달을 여는 함수
function openModal(day) {
    document.getElementById('modal-date').innerText = `3월 ${day}일 내역`;
    modal.style.display = 'flex'; // 숨겨진 커튼을 걷어냅니다!
}

// 2. 모달을 닫는 함수
function closeModal() {
    modal.style.display = 'none'; // 다시 커튼을 칩니다.
}

// 3. 달력 칸들에 클릭 이벤트 연결
document.querySelectorAll('.calendar-table td').forEach(td => {
    td.addEventListener('click', function() {
        const day = this.innerText.trim();
        if(day !== "") {
            openModal(day);
        }
    });
});