function deleteMaterial(endpoint) {
    if (confirm("Bạn có chắc chắn xóa không?") === true) {
        fetch(endpoint, {
            method: "delete"
        }).then(res => {
            if (res.status === 204)
                location.reload();
            else
                alert("lỗi hệ thống");
        });
    }
}