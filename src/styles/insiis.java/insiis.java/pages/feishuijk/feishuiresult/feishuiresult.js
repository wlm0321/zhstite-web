function save(){}
function clear(){
   odin.reset();
}
function setinfo(response){

}
function compute(){}
function query(){}


function select1(response){
	document.all.aac001.value=response.aac001;
	setValue();
}
function setValue(){ 
	var aac001=document.all.aac001.value;
	var aae002a=(document.all.aae002a.value).replace(/-/g,"");
	var aae002b=(document.all.aae002b.value).replace(/-/g,"");
	var sql1="select rownum nump,a.* from (select distinct to_char(a.aae036,'yyyy') || a.ezd001 ywdh,a.aae135,a.aac003,a.ezd003,to_char(a.ezd004,'yyyy/mm/dd') ezd004,decode((select count(1) from cz23 where ezd001=-d.ezd001),1,'已退款',decode(a.ezd007,'0','未到账','1','已到账','其他')) ezd007 ";
	sql1=sql1+" from adf2 a, cz22 b,ac01 c,cz23 d where a.ezd001 = b.ezd001 and a.eac001 = c.eac001 and a.ezd001 = d.ezd001 and d.eae337='0' " 
	if(aae002a!=null&&aae002a!=''&&aae002a!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')>="+aae002a;
	}
	if(aae002b!=null&&aae002b!=''&&aae002b!='undefined'){
		sql1=sql1+" and to_char(a.aae036,'yyyymmdd')<="+aae002b;
	}
	sql1=sql1+"and c.aac001 ="+aac001+") a";
	 //odin.alert(sql1);
	odin.loadPageGridWithQueryParams("list1",{querySQL:sql1,sqlType:"SQL"});
	
}

function opsenoToRollbackUrl(nump){ 
return "<input type='button' value='查询' onclick='chaxun("+nump+")'/>"
}
function selePrint(){
	
}
function chaxun(nump){
	var gridItemStore=Ext.getCmp("list1").store;
	var YWDH=gridItemStore.data.itemAt(nump-1).get('ywdh'); 
	//alert(YWDH);
	getDataDictionary(YWDH,checkPersonInsureSuess,null);
	
}

function checkPersonInsureSuess(response){
	//alert(response.data);
	document.all.Noticeno.value=response.data.noticeno;
	document.all.channelno.value=response.data.channelno;
	document.all.originalnoticeno.value=response.data.originalnoticeno;
	document.all.checkcode.value=response.data.checkcode;
	document.all.paylistno.value=response.data.paylistno;
	document.all.payno.value=response.data.payno;
	document.all.certificateno.value=response.data.certificateno;
	document.all.ywcode.value=response.data.ywcode;
	document.all.tradecode.value=response.data.tradecode;
	document.all.tradename.value=response.data.tradename;
	document.all.waycode.value=response.data.waycode;
	document.all.wayname.value=response.data.wayname;
	document.all.tradeno.value=response.data.tradeno;
	document.all.tradedate.value=response.data.tradedate;
	document.all.paymoney.value=response.data.paymoney;
	document.all.paydate.value=response.data.paydate;
	document.all.paytime.value=response.data.paytime;
	
	setValue();
}




function failfun(response){
	//odin.reset();
}

