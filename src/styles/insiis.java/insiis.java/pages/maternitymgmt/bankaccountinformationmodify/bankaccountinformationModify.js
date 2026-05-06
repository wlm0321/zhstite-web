
var aaz002="";
function query(){
 	var sql="";
    var aaz216=document.all.aaz216.value;
    if(aaz216!=null&&aaz216!=""){
    sql+="and aaz217 in (select aaz217 from KC25  where aaz216='"+aaz216+"')"; 
    }
 	var querySQL=" select aaz002,aae008,aae009,aae010 from MC08 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
		document.all.aaz002.value=ds.itemAt(rowIndex).get("aaz002");
		aaz002=ds.itemAt(rowIndex).get("aaz002");
		odin.setSelectValue("aae008",ds.itemAt(rowIndex).get("aae008"));
		document.all.aae009.value=ds.itemAt(rowIndex).get("aae009");
		document.all.aae010.value=ds.itemAt(rowIndex).get("aae010"); 
	}

function doSuccess(){
	alert("保存成功");
}

function save(){
     if(aaz002==""){
      alert('没有要修改的数据');
     }else{
	 odin.submit(document.all.BankAccountInformationModifyForm,doSuccess,null); 
	 } 
}




