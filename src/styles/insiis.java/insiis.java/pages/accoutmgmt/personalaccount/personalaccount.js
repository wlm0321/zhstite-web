
function clear(){
	odin.reset();	
}

function save(){
		odin.submit(document.personalaccount_renhqForm,saveSuccess,failfun);
}
function saveSuccess(response){
		alert('个体结算成功');
		odin.reset(); 
}


function failfun(response){
			alert('个体结算失败');
	odin.reset();
}


