function clear(){
	odin.reset();
}

function query(){
	var ead184 = document.all.ead184.value;
	getFundEntryByICBCB(ead184, getSucc, null);
}

function getSucc(response){
	document.all.ead001.value = response.data.ead001;
	document.all.aac003.value = response.data.aac003;
	document.all.aae135.value = response.data.aae135;
	odin.setSelectValue('aae140', response.data.aae140);
	odin.setComboReadOnly('aae140',true);
	document.all.eaz106.value = response.data.eaz106;
	document.all.aae079.value = odin.Ajax.formatDateTime(response.data.aae079);
	document.all.aae008b.value = response.data.aae008b;
	document.all.ead187.value = response.data.ead187;
	document.all.ead188.value = response.data.ead188;
}

function compute(){}

function save(){
	odin.submit(document.fundEntryByICBCBackForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}

