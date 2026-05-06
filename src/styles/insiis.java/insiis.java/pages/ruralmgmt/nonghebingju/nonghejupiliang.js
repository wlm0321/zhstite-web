	function getinfo(){
		sql="select b.aac001,b.aae135,b.eac001,b.aac003,b.aac006 from ac60 a,ac01 b,icn4 d where a.aac001=b.aac001 and a.eae003='14' and aae116='0' and a.aac001=d.aac001 ";
	//	sql+=" and exists (select * from ac60 c where eae003='12' and aae116='0' and c.aac001=a.aac001)";
		if(document.all.kssj.value){
			sql+=" and to_char(d.aic162,'yyyymmdd')>="+document.all.kssj.value.replace(/-/g,'');
		}
		if(document.all.jssj.value){
			sql+=" and to_char(d.aic162,'yyyymmdd')<="+document.all.jssj.value.replace(/-/g,'');
		}
		if(document.all.aac001.value!=null&&document.all.aac001.value!=""){
			sql+=" and a.aac001="+document.all.aac001.value;
		}
//		odin.alert(sql);
		odin.loadPageGridWithQueryParams("list1",{querySQL:sql,sqlType:"SQL"});
	}
	function save(){
		var gridItemStore=Ext.getCmp("list1").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aae135"){		
						rizhi=rizhi+"身份证:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aac003"){
						rizhi=rizhi+"姓名:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
			
				}
				j++;
			}}
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
    	document.all.rizhi.value=rizhi;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    		return ;
    	}
    	odin.submit(NongBHeJuBplForm,doSuccess,null);
	}
	function doSuccess(){
		alert ("保存成功");
		odin.reset();
	}
	function doSelect(record){
		document.all.aac001.value=record.aac001;
	}
	function doReset(){
		odin.reset();
	}

