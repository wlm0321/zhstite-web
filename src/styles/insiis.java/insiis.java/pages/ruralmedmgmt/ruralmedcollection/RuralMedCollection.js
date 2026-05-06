
//生成新农医缴费数据
function save(){
	odin.submit(document.ruralmedcollectionForm, saveSuccess, null);
}

//完成
function saveSuccess(response){
	if(response.data != null){
		document.all.aae022_dae.value = response.data.aae022_dae;
		document.all.aae024_dae.value = response.data.aae024_dae;
		document.all.aae026_dae.value = response.data.aae026_dae;
		document.all.aae028_dae.value = response.data.aae028_dae;
		document.all.aae022_xiaoe.value = response.data.aae022_xiaoe;
		document.all.aae024_xiaoe.value = response.data.aae024_xiaoe;
		document.all.aae026_xiaoe.value = response.data.aae026_xiaoe;
		document.all.aae028_xiaoe.value = response.data.aae028_xiaoe;
	}
}

function clear(){
	odin.reset();
}
function compute(){}
function query(){}

