function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	document.all.eac001.value = record.eac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	var aac001 = document.all.aac001.value;
	var sql="select d.sblsh,b.aac003,substr(a.aae003,0,4) aae003, c.aab004, d.gryjje "+
		  	"from ac43 a, ac01 b, ae10 c,tax6205 d "+
		 	"where a.aaz001 = c.aaz001 "+
		  	"and a.aac001 = b.aac001 "+
		    "and a.aaz223 = d.sblsh "+
		    "and aae140 = 25 "+
		    "and aae017 = 0 "+
		    "and eac002 = 0 "+
		    "and aae078 = 0 "+
		    "and not exists (select 1 from tax6211 where sblsh = a.aaz223) ";
	sql+=" and a.aac001 = "+record.aac001;
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	grid1=setGridValue("grid1");
}

function save(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
			j++;
		 }		 
	}
	if(document.all.aac001.value==""){
		alert("未选择人员");
		return;
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveData.value=store;
    	if(store==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(weidaozhanghexiaoForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function clear(){
	odin.reset();
}

