	function add(){
		document.getElementById("div1").style.display="";
		document.getElementById("div2").style.display="none";
		document.getElementById("div3").style.display="none";
	}	 
	function modify(){
		document.getElementById("div1").style.display="none";
		document.getElementById("div2").style.display="";
		document.getElementById("div3").style.display="none";
	}
	function dele(){	
		document.getElementById("div1").style.display="none";
		document.getElementById("div2").style.display="none";
		document.getElementById("div3").style.display="";
	}
	function save1(){
		document.all.flag.value='1';
		if(document.all.eae022.value==""||document.all.eae022.value==null){
 			alert("请填写调整政策ID");
 			return;
 		}
 		if(document.all.aaa036.value==""||document.all.aaa036.value==null){
 			alert("请填写待遇项目代码");
 			return;
 		}
 		if(document.all.aaa037.value==""||document.all.aaa037.value==null){
 			alert("请填写待遇项目名称");
 			return;
 		}
 		if(document.all.eae029.value==""||document.all.eae029.value==null){
 			alert("请填写调整方式");
 			return;
 		}
 		if(document.all.eae030.value==""||document.all.eae030.value==null){
 			alert("请填写调整值");
 			return;
 		}
 		document.all.rizhi.value="新增-项目名称："+document.all.aaa037.value+";项目代码："+document.all.aaa036.value;
 		odin.submit(MaintainForm,doSuccess,null)
	}
	function save2(){
		document.all.flag.value='2';
		var gridItemStore=Ext.getCmp("list").store;
		var saveData=new Array();
		var j=0;
		var rizhi="修改-";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aaa036"){		
						rizhi=rizhi+"待遇项目代码:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aaa037"){
						rizhi=rizhi+"待遇项目名称:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
			
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
    	document.all.rizhi.value=rizhi;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(MaintainForm,doSuccess,null)
	}
	function save3(){
		document.all.flag.value='3';
		var gridItemStore=Ext.getCmp("list2").store;
		var saveData=new Array();
		var j=0;
		var rizhi="删除-";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aaa036"){		
						rizhi=rizhi+"待遇项目代码:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aaa037"){
						rizhi=rizhi+"待遇项目名称:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
			
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
    	document.all.rizhi.value=rizhi;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(MaintainForm,doSuccess,null)
		
	}
	function getInfo(){
		var sql="select df02.*,case when exists(select * from df03 where aaz308=df02.aaz308 ) then '1' else '0' end nfbs,df02.eae022 cccccc from df02 where 1=1 "
		if(document.all.eae022_1.value!=null&&document.all.eae022_1.value!=""){
		 sql=sql+" and eae022='"+document.all.eae022_1.value+"'";
		}
		if(document.all.aae041_1.value!=null&&document.all.aae041_1.value!=""){
		 sql=sql+" and aae041='"+document.all.aae041_1.value+"'";
		}
		if(document.all.aaa037_1.value!=null&&document.all.aaa037_1.value!=""){
		 sql=sql+" and aaa037_1='"+document.all.aaa037_1.value+"'";
		}
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
 //   	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list', params);
	}
	function getInfo2(){
		var sql="select df02.*,case when exists(select * from df03 where aaz308=df02.aaz308 ) then '1' else '0' end nfbs,df02.eae022 cccccc from df02 where not exists(select 1 from df03 where aaz308=df02.aaz308 ) "
		if(document.all.eae022_2.value!=null&&document.all.eae022_2.value!=""){
		 sql=sql+" and eae022='"+document.all.eae022_2.value+"'";
		}
		if(document.all.aae041_2.value!=null&&document.all.aae041_2.value!=""){
		 sql=sql+" and aae041='"+document.all.aae041_2.value+"'";
		}
		if(document.all.aaa037_2.value!=null&&document.all.aaa037_2.value!=""){
		 sql=sql+" and aaa037_1='"+document.all.aaa037_1.value+"'";
		}
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
  //  	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list2', params);
	}
	 function deleteThis(){
	 	var gridItemStore=Ext.getCmp("list").store;
		var AlertQueryLst=gridItemStore.data;
		var itemData = new Array(AlertQueryLst.length);	
		var j=0;
		for(var i=0;i<AlertQueryLst.length;i++){
 			
			if(gridItemStore.data.itemAt(i).get('isselect')==true){			
 				if(gridItemStore.data.itemAt(i).get('nfbs')=='1'){
 					alert("包含后续业务的政策不能删除");
 					return;
 				}else{
 					odin.ext.getCmp('list').store.remove(odin.ext.getCmp('list').store.getAt(i));
 				}
 			}
		}
	 }

 function modifyThis(){
 
 	var gridItemStore=Ext.getCmp("list").store;
	var count=0;
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true){
			if(gridItemStore.data.itemAt(i).get('nfbs')=='1'){
 					alert("包含后续业务的政策不能修改");
 					return;
 				}
 			count=count+1;
 			j=i;
		}}
		if(count>1){ alert("您已选择多条信息修改待遇调整政策不作显示")
		document.all.xuhao.value='99999999';
		}else{
			odin.setSelectValue("eae022",gridItemStore.data.itemAt(j).get("eae022"));
			odin.setSelectValue("eae029",gridItemStore.data.itemAt(j).get("eae029"));
		//	document.all.eae022.value=gridItemStore.data.itemAt(j).get("eae022");
			document.all.aae041.value=gridItemStore.data.itemAt(j).get("aae041");
			document.all.eae060.value=gridItemStore.data.itemAt(j).get("eae060");
			document.all.aae042.value=gridItemStore.data.itemAt(j).get("aae042");
			document.all.aaa036.value=gridItemStore.data.itemAt(j).get("aaa036");
			document.all.aaa037.value=gridItemStore.data.itemAt(j).get("aaa037");
			document.all.eae003.value=gridItemStore.data.itemAt(j).get("eae003");
		//	document.all.eae029.value=gridItemStore.data.itemAt(j).get("eae029");
			document.all.eae030.value=gridItemStore.data.itemAt(j).get("eae030");
			document.all.eac163.value=gridItemStore.data.itemAt(j).get("eac163");
			document.all.aaz308.value=gridItemStore.data.itemAt(j).get("aaz308");
			document.all.nfbs.value=gridItemStore.data.itemAt(j).get("nfbs");
			document.all.xuhao.value=gridItemStore.data.itemAt(j).get("xuhao");
			document.all.aaz002.value=gridItemStore.data.itemAt(j).get("aaz002");
			document.all.aae002.value=gridItemStore.data.itemAt(j).get("aae002");
			document.all.eae031.value=gridItemStore.data.itemAt(j).get("eae031");
			document.all.prseno.value=gridItemStore.data.itemAt(j).get("prseno");
			document.all.flag.value=gridItemStore.data.itemAt(j).get("flag");
			document.all.aaa157.value=gridItemStore.data.itemAt(j).get("aaa157");
			document.all.cccccc.value=gridItemStore.data.itemAt(j).get("cccccc");
		}
	
 }
 function modifySure(){
 		if(document.all.eae022.value==""||document.all.eae022.value==null){
 			alert("请填写调整政策ID");
 			return;
 		}
 		if(document.all.aaa036.value==""||document.all.aaa036.value==null){
 			alert("请填写待遇项目代码");
 			return;
 		}
 		if(document.all.aaa037.value==""||document.all.aaa037.value==null){
 			alert("请填写待遇项目名称");
 			return;
 		}
 		if(document.all.eae029.value==""||document.all.eae029.value==null){
 			alert("请填写调整方式");
 			return;
 		}
 		if(document.all.eae030.value==""||document.all.eae030.value==null){
 			alert("请填写调整值");
 			return;
 		}
 	var gridItemStore=Ext.getCmp("list").store;
 	var AlertQueryLst=gridItemStore.data;
	var itemData = new Array(AlertQueryLst.length);
	for(var i=0;i<gridItemStore.data.length;i++){
		aa=gridItemStore.data.itemAt(i);
		itemData[i] = new Ext.data.Record({});
 		if(gridItemStore.data.itemAt(i).get('isselect')==true){
 				itemData[i].data.eae022=document.all.eae022.value;
 				itemData[i].data.aae041=document.all.aae041.value;
 				itemData[i].data.aae042=document.all.aae042.value;
 				itemData[i].data.aaa036=document.all.aaa036.value;
 				itemData[i].data.aaa037=document.all.aaa037.value;
 				itemData[i].data.eae029=document.all.eae029.value;
 				itemData[i].data.eae030=document.all.eae030.value;
 				itemData[i].data.eae060=aa.get("eae060");
 				itemData[i].data.eae003=aa.get("eae003");
 				itemData[i].data.eac163=aa.get("eac163");
 				itemData[i].data.aaz308=aa.get("aaz308");
 				itemData[i].data.nfbs=aa.get("nfbs");
 				itemData[i].data.aaz002=aa.get("aaz002");
 				itemData[i].data.aae002=aa.get("aae002");
 				itemData[i].data.eae031=aa.get("eae031");
 				itemData[i].data.prseno=aa.get("prseno");
 				itemData[i].data.flag=aa.get("flag");
 				itemData[i].data.aaa157=aa.get("aaa157");
 				itemData[i].data.cccccc=aa.get("cccccc");
 				itemData[i].data.isselect=aa.get("isselect");
 		}else{	
 				itemData[i].data.isselect=aa.get("isselect");
				itemData[i].data.eae022=aa.get("eae022");
 				itemData[i].data.aae041=aa.get("aae041");
 				itemData[i].data.aae042=aa.get("aae042");
 				itemData[i].data.eae060=aa.get("eae060");
 				itemData[i].data.aaa036=aa.get("aaa036");
 				itemData[i].data.aaa037=aa.get("aaa037");
 				itemData[i].data.eae003=aa.get("eae003");
 				itemData[i].data.eae029=aa.get("eae029");
 				itemData[i].data.eae030=aa.get("eae030");
 				itemData[i].data.eac163=aa.get("eac163");
 				itemData[i].data.aaz308=aa.get("aaz308");
 				itemData[i].data.nfbs=aa.get("nfbs");
 				itemData[i].data.aaz002=aa.get("aaz002");
 				itemData[i].data.aae002=aa.get("aae002");
 				itemData[i].data.eae031=aa.get("eae031");
 				itemData[i].data.prseno=aa.get("prseno");
 				itemData[i].data.flag=aa.get("flag");
 				itemData[i].data.aaa157=aa.get("aaa157");
 				itemData[i].data.cccccc=aa.get("cccccc");				
 		}
 		
 	}
 		gridItemStore.removeAll();
		gridItemStore.add(itemData);
 }
 function seleAll(){
	var gridItemStore=Ext.getCmp("list").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',true);
			}
			}
}
	var canSave = false;
	var arrayStore = new Array(); 
	var fileNameSim = "退休人员基本档案信息查询";
	var sheetNameSim = "退休人员基本档案信息查询";
	var querySQLSim = "";
	
	function eae003Change(){
		arrayStore = new Array(); 
		document.all.aaa036.value ="";
		document.all.aaa037.value ="";	
	}
	
	function save(){
    	var gridItemStore=Ext.getCmp("list").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aaa036"){		
						rizhi=rizhi+"待遇项目代码:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aaa037"){
						rizhi=rizhi+"待遇项目名称:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
			
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
    	document.all.rizhi.value=rizhi;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(MaintainForm,doSuccess,null)
		}
		

    
    function doSuccess(response){
  		odin.alert("保存成功",other);
    }	
    
    function other(){
    	odin.reset();
	}
    
  

