

function query(){
	var eke054 = document.all.eke054.value;
	if(eke054==null||eke054==""){
		alert("请输入年度！");
		return;
	}else{
		var eac001 = document.all.eac001.value;
	    var sql="";
	  	sql = " select b.aac001,a.aae001,b.eac001,b.aac003,b.aae135,a.aab301,a.eab009,a.aae140,a.aae050,a.aae053,a.aae054,a.aae055,a.aae013 " +
			  " from kc74 a,ac01 b where b.aac001=a.aac001 and aae040='2' and a.aae100='1' " +
			  " and not exists(select 1 from kcid where aac001=a.aac001 and eke054=a.aae001 and aae016 in ('0', '1')) and a.aae001="+eke054;
	    if(eac001!=null&&eac001!=""){
	    	sql =sql+ " and b.eac001 ='" + eac001 + "'";
	    }
	 	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
	 	odin.loadPageGridWithQueryParams('grid1', params);
	}
}

function save(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')==true){
			saveData[j]={};
			for(k in gridItemStore.data.itemAt(i).data){
				saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
			}
			j++;
		}
	}
	if(j==0){
		alert("未选中任何数据！");
		return;
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
    document.all.grid1Data.value=store;
	odin.submit(document.all.OutExamGeneForm,saveSuccess,null);
}

function saveSuccess(){
	alert("保存成功");
	query();
}



