function onQuery(){
	//alert("1");
	var aae002_str = document.all.aae002_str.value;
	//alert(aae002_str);
	var aae002_end = document.all.aae002_end.value;
	var aaz107 = document.all.aaz107.value;
	var sql="";
	if(aae002_str==''){
		odin.alert("请先输入开始年月!");
		return;
	}
	//alert("2");
	sql="select id,aaa027,aae002,akb020,aae044,to_char(akc194,'yyyy-mm-hh hh24:mi:ss') akc194,aae008,aae009,aae010,akc264,elc007,aaz272,decode(aka018,'0','未结算','1','已结算') aka018 from r_ch04 a where 1=1 ";
	if(aae002_str!=''&&aae002_str!=null){
		sql=sql + " and a.aae002>='"+aae002_str+"'";
	}
	if(aae002_end!=''&&aae002_end!=null){
		sql=sql + " and a.aae002<='"+aae002_end+"'";
	}
	if(aaz107!=''&&aaz107!=null){
		sql=sql + " and a.akb020='"+aaz107+"'";
	}
	var params = {};
	params.querySQL = sql ;
	params.sqlType = "SQL";
	//odin.alert(sql);
	odin.loadPageGridWithQueryParams('grid1', params);
}

function onSave(){
	    var gridItemStore=Ext.getCmp("grid1").store;
		var check="";
		var saveData=new Array();
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
				  saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				  //alert(gridItemStore.data.itemAt(i).data[k]);
				}
				j++;
			}
			var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		    document.all.saveData.value=store;
	
	//alert("besave");
	//var store = odin.ext.getCmp('grid1').store;
	//alert("besave1");
    //odin.getGridJsonData("grid1");
    
    //alert("save");
	odin.submit(document.ChxmonthlyverifyForm,saveSuccess,null);
}

function saveSuccess(){
	alert("结算成功");
	odin.reset();
}
function failsave(response){
	alert(response.mainMessage+response.detailMessage);
	return false;
}




