function getPersonInfo(recode){
	document.all.aac001.value=recode.aac001;
	document.all.aae135.value=recode.aae135;
	document.all.eac001.value=recode.eac001;
	document.all.aac003.value=recode.aac003;
	getAc43();
	
}
function getAc43(){
	var sql=" select aaz223,aae140,aac001,aae003,aae020,aae021,aae022,aae023,'1' bjhsnm,to_char(aae079,'yyyy-mm-dd') aae079 from ac43";
	sql+=" where aaa115 in('009','039') and aae140='10' ";
	
	if(document.all.aac001.value){
		sql+=" and aac001 ="+document.all.aac001.value;
	}else{
		alert("请输入人员");
		return;
	}
	sql+=" order by aae003"
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}

function save(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
			if(gridItemStore.data.itemAt(i).get("aae003")==""||null==gridItemStore.data.itemAt(i).get("aae003")
			||gridItemStore.data.itemAt(i).get("aae003")==0){
				alert("请正确填写第"+(i+1)+"行业务期");
				return;
			}
			if(gridItemStore.data.itemAt(i).get("bjhsnm")==""||null==gridItemStore.data.itemAt(i).get("bjhsnm")){
				alert("请选择"+gridItemStore.data.itemAt(i).get("aae003")+"是本年本金还是上年末累计本金");
				return;
			}
			if(gridItemStore.data.itemAt(i).get("aae079")==""||null==gridItemStore.data.itemAt(i).get("aae079")){
				alert("请填写"+gridItemStore.data.itemAt(i).get("aae003")+"到账时间");
				return;
			}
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
    	odin.submit(OldAccountErrorTiaoZhengForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
}
function addrow(){
	var ccc=new Ext.data.Record({});
	ccc.data.check=true;
	ccc.data.aac001=document.all.aac001.value;
	ccc.data.aae140='10';
	ccc.data.aae020=0;
	ccc.data.aae021=0;
	ccc.data.aae022=0;
	ccc.data.aae023=0;
	ccc.data.aae079='2019-01-01';
	Ext.getCmp("grid1").store.add(ccc);
}
function clear(){
}

