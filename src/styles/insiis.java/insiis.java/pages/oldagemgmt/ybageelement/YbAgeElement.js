function retriveInfo(response){
	document.all.aac001.value=response.aac001;
	var aac001=document.all.aac001.value;
	//alert ("----");
	newInfo();
	
}


function newInfo(){
	var aac001=document.all.aac001.value;
	var sql1="SELECT aae001,to_number(ybnx) ybnx,to_number(ylnx) ylnx,to_number(synx) synx,to_number(bzdnx) bzdnx,'' hz,to_number(qcnx) qcnx FROM ( "+
" SELECT floor(aae003 / 100) AAE001, SUM(DECODE(AAE140, 20, EAC003, 0)) ybnx,SUM(DECODE(AAE140, 10, EAC003, 0)) ylnx,SUM(DECODE(AAE140, 11, EAC003, 0)) synx,SUM(DECODE(AAE140, 13, EAC003, 0)) bzdnx,count(distinct aae003) qcnx "+
" FROM AC43 WHERE EAC002 = '0' AND EAC003 <> 0 AND AAE017 = '0' AND AAE140 IN ('10', '11', '13','20') AND aae078 <> '0' AND AAE003 < 201501 and aac001='"+aac001+"' group by floor(aae003 / 100) "+
" union all "+
" SELECT floor(aae003 / 100) AAE001,SUM(DECODE(AAE140, 20, EAC003, 0)) ybnx,0 ylnx,0 synx,0 bzdnx,count(distinct aae003) qcnx "+
"FROM AC43 WHERE EAC002 = '0' AND EAC003 <> '0' AND AAE017 = '0' AND AAE140 ='20' AND aae078 <> '0' AND AAE003 >= 201501 and aac001="+aac001+" group by floor(aae003 / 100)   ) "+
"order by aae001";
//alert (sql1);

   odin.loadPageGridWithQueryParams("gridItem",{querySQL:sql1,sqlType:"SQL"});
   geizhnx(aac001,geizhnxSucc,null);

}
function geizhnxSucc(response){
	document.all.zhnx.value=response.data;
}


function save()
{
	var benefitListStore=Ext.getCmp("gridItem").store;
	if(benefitListStore.data.length==0){
		odin.alert("无需要保存的数据！");
		return;
	}
 	odin.submit(document.YBAgeElementForm,doSuccess,null);
}

function doSuccess()
{
	odin.alert("保存成功",other);
}

function other(){
	odin.reset();
}


function query(){}
function clear(){}
function compute(){}

