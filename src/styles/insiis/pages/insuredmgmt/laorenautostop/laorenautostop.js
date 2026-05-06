
function getIc02(){
	var sql=" select c.aab001,d.aab004,a.aac003,a.eac001,a.aae135,a.aac004,a.aac006,b.eac066,b.aac031,b.aaz157,b.aaz159 "+
            "from ac01 a,ac20 b,ab01 c,ae10 d "+
            "where a.aac001=b.aac001 "+
            "and b.aaz001=c.aaz001 "+
            "and b.aaz001=d.aaz001 "+
            "and b.aac031='1' "+
            "and b.aae140='30' ";
	if(document.all.eac066.value){
		sql+=" and b.eac066="+document.all.eac066.value;
	}else{
		alert("请选择人员参保身份");
		return;
	}
	if(document.all.aac001.value){
		sql+=" and a.aac001="+document.all.aac001.value;
	}
	if(document.all.aaz001.value){
		sql+=" and b.aaz001="+document.all.aaz001.value;
		alert(sql);
	}
	if(document.all.aac031.value){
		sql+=" and a.aac031="+document.all.aac031.value;
	}
	if(document.all.aac004.value){
		sql+=" and a.aac004="+document.all.aac004.value;
	}
	sql+="and ((aac004=1 and sbp_common.F_CalcMonthsMar(substr(aac006,0,6),to_char(sysdate,'yyyymm'))>780) "+ 
		 "or (aac004=2 and sbp_common.F_CalcMonthsMar(substr(aac006,0,6),to_char(sysdate,'yyyymm'))>720))"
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
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveData.value=store;
    	if(store==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(LaorenautoForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function clear(){
	odin.reset();
}

