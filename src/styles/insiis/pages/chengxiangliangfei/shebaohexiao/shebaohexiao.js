function doSelect(record){
	document.all.aac001.value = record.aac001;
	query();
}
function query(){
	var aac001=document.all.aac001.value;
	if(document.all.aac001.value==''){
		alert("无人员信息");
		return;
	}
	var sql1 =" select sblsh, sszzrq, ssqsrq, decode(zszmbm,'1021001002330000','居民养老','1021200012330000','居民医疗','其他') zszmbm, gryjje,decode(fsbz,0,'未发送','已发送') fsbz from tax6205 a "; 
		sql1+=" where sbbm = "+aac001;
		sql1+="  and zszmbm in ('1021001002330000', '1021200012330000') and nvl(a.hxbj,0)=0 and not exists (select 1 from ac43 where aaz223 = sblsh)";
   odin.loadPageGridWithQueryParams("grid",{querySQL:sql1,sqlType:"SQL"});
	
}

function isSelectedOrNot()
	{
		var gridData=Ext.getCmp('grid').store.data;
		var k=0;
		for(var i=0;i<gridData.length;i++)
		{
			if(gridData.itemAt(i).get('check')==true)
				k++;
		}
		if(k==0)
			return false;
		else 
			return true;
	}

function doReset(){
    odin.reset();
}
function save(){
	if(isSelectedOrNot()==true)
		{
			odin.getGridJsonData("grid");
			odin.submit(document.ShebaohexiaoForm,saveSucc, null);
		}
		else
		{
			alert('请选择退费记录再保存');
			return false;
		}
}
function saveSucc(response){
	alert('保存成功');	
    odin.reset();
}
function clear(){}
function compute(){}

function checkBankFail(response){
	odin.showErrorMessage(response);
}

