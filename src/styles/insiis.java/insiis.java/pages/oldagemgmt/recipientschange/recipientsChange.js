function doSelect(response)
{
	
	document.all.aac001.value=response.aac001;
	document.all.aae135.value=response.aae135;
	document.all.eac001.value=response.eac001;
	document.all.aac003.value=response.aac003;
	var aac001=document.all.aac001.value;
	getInformation(aac001,getSucc,null);
}
function getSucc(response)
{
	odin.setSelectValue('aae145',response.data.aae145);
	document.all.eac014.value=response.data.eac014;
	document.all.eac015.value=response.data.eac015;
	document.all.eac016.value=response.data.eac016;
	odin.setSelectValue('eae021',response.data.eae021);
	
	document.all.aae133.value=response.data.aae133;
	document.all.aae136.value=response.data.aae136;
	odin.setSelectValue('aae008',response.data.aae008);
	
	document.all.aae009.value=response.data.aae009;
	document.all.aae010.value=response.data.aae010;
	document.all.aae005.value=response.data.aae005;
	document.all.eaz049.value=response.data.eaz049;
}

function doReset()
{
	odin.reset();
}
function save()
{
	odin.submit(RecipientChangeForm,saveSucc,null);
}
function saveSucc()
{
	alert("保存成功！");
	odin.reset();
}

