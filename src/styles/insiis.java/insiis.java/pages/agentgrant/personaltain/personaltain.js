    function ryxz(){
    	document.getElementById("div1").style.display="none";
		document.getElementById("div2").style.display="";
		document.getElementById("div3").style.display="";
		
	var gridItemStore=Ext.getCmp("list2").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true){
			var aa=gridItemStore.data.itemAt(i);
			document.getElementById("lab1").innerHTML="已选待遇项目代码为："+aa.get("aaa036")+",待遇项目名称为："+aa.get("aaa037")+",调整值为:"+aa.get("eae030");
			count++;
 			return;
		}
		}
		if(count==0){
			document.getElementById("lab1").innerHTML='tip:请选择待遇项目';
		}
    }
    function xmxz(){
    	document.getElementById("div1").style.display="";
		document.getElementById("div2").style.display="none";
		document.getElementById("div3").style.display="";
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect2')==true){
			var aa=gridItemStore.data.itemAt(i);
			count++;
		}
		}
		if(count==0){
			document.getElementById("lab1").innerHTML='tip:请选择待遇人员';
		}else{
			document.getElementById("lab1").innerHTML='tip:已经选择'+count+"人";
		}
    }
    
	function setList1(){
		var aac001=document.all.aac001.value;
		var aaz001=document.all.aaz001.value;
		var aae116=document.all.aae116.value;
		var eae007=document.all.eae007.value;
		//var eae007f=document.all.eae007f.value;
	//	var eae007d=document.all.eae007d.value;
		var eae008=document.all.eae008.value;
	//	var eae008f=document.all.eae008f.value;
	//	var eae008d=document.all.eae008d.value;
		var sql = "select (select aab001 from ab01 where aaz001=df01.aaz001) aab001,(select aab004 from ae10 where aaz001=df01.aaz001)aab004, "+
		 "ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,ac01.aac006,ac01.aac001 from df01 df01,ac01 ac01 where df01.eae003='86' and df01.aac001=ac01.aac001";
		if(aaz001!=null&&aaz001!=""&&aaz001!="undefined"){
			sql=sql+ " and df01.aaz001="+aaz001;
		}
		if(aac001!=null&&aac001!=""&&aac001!="undefined"){
			sql=sql+ " and df01.aac001="+aac001;
		}
		if(aae116!=null&&aae116!=""){
			sql=sql+ " and df01.aae116='"+aae116 +"' ";
		}
		if(eae007){				
			sql=sql+" and df01.eae007>="+ eae007;
		}
		if(eae008){				
			sql=sql+" and df01.eae008<="+ eae008;
		}
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
   //	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list1', params);
	}
	function setList2(){
		var eae002=document.all.eae002.value;
		var aaa036=document.all.aaa036.value;
		var aaa037=document.all.aaa037.value;
		var eae029=document.all.eae029.value;
		var eae030=document.all.eae030.value;
		var aae041=document.all.aae041.value;
		var aae042=document.all.aae042.value;
		var dd=new Date();
		var aa=dd.getFullYear()*100+dd.getMonth()+1;
		
		var sql="select * from df02 df02 where 1=1 ";
		if(eae002!=null&&eae002!=""){
			sql=sql+ " and df02.eae022='"+eae002+"'";
		}
		if(aaa036!=null&&aaa036!=""){
			sql=sql+ " and df02.aaa036='"+aaa036+"'";
		}
		if(aaa037!=null&&aaa037!=""){
			sql=sql+ " and df02.aaa037='"+aaa037+"'";
		}
		if(eae029!=null&&eae029!=""){
			sql=sql+ " and df02.eae029='"+eae029+"'";
		}
		if(eae030!=null&&eae030!=""){
			sql=sql+ " and df02.eae030='"+eae030+"'";
		}
		if(aae041!=null&&aae041!=""){
			sql=sql+ " and df02.aae041='"+aae041+"'";
		}
		if(aae042!=null&&aae042!=""){
			sql=sql+ " and df02.aae042='"+aae042+"'";
		}
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
 //   	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list2', params);		
	}
	
	function check1(grid,rowIndex,event){
		var gridItemStore=Ext.getCmp("list2").store;
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list2').store.data.itemAt(i).set('isselect',false);
		}
		odin.ext.getCmp('list2').store.data.itemAt(rowIndex).set('isselect',true);
	}
	function check2(grid,rowIndex,event){
		var gridItemStore=Ext.getCmp("list2").store;
		var count=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
		if(count>1){
			alert("只能选择一个项目");
			for(var i=0;i<gridItemStore.data.length;i++){
				odin.ext.getCmp('list2').store.data.itemAt(i).set('isselect',false);
			}
		}
		
	}
	function seleAll(){
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect2')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect2',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect2',true);
			}
			}
	}
	function eae008Change(){
		var eae008=document.all.eae008.value;
		if(eae008=="between"){
			document.getElementById("eae008d").style.display="block";
		}else{
			document.getElementById("eae008d").style.display="none";
		}
	}
	function eae007Change(){
	
		var eae007=document.all.eae007.value;
		if(eae007=="between"){
			document.getElementById("eae007d").style.display="block";
			
		}else{
			document.getElementById("eae007d").style.display="none"
		}
	}
	function PersonInfo(recode){
		document.all.aac001.value=recode.aac001;
	}
	function doChange(recode){

	}
	function doQuery(){
	}
	function download(){
	}
	function doQuery1(){
	}
	function save(){
		var aaz308;
		var jine=0;
		var gridItemStore=Ext.getCmp("list2").store;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true){
				aaz308=gridItemStore.data.itemAt(i).get('aaz308');
				rizhi="项目代码："+gridItemStore.data.itemAt(i).get('aaa036')+","
					  "项目名称："+gridItemStore.data.itemAt(i).get('aaa037');
			//	jine=parseFloat(gridItemStore.data.itemAt(i).get('eae030'));
				jine=gridItemStore.data.itemAt(i).get('eae030');			
			} 			
		}
		var gridItem=Ext.getCmp("list1").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItem.data.length;i++){
			if(gridItem.data.itemAt(i).get('isselect2')==true){	
				saveData[j]={aaz308:aaz308,eae034:jine,aac001:gridItem.data.itemAt(i).get("aac001")};
//				saveData[j][aaz308]=aaz308;
//				saveData[j][eae034]=eae030;
//				saveData[j][aac001]=gridItemStore.data.itemAt(i).data[aac001];
//				for(k in gridItem.data.itemAt(i).data){
//					if(k=="aac001"){
//						saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
//					}			
//				}
				j++;
			}}
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
 //  		odin.alert(document.all.saveDate.value);
    	document.all.rizhi.value=rizhi+",人数:"+j;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(PersonaltainForm,doSuccess,null)
	}
	function doSuccess(){
		alert("保存成功");
	}
	function canBenefitPause(){
	}
	function expPersonInfo(){
	}
	function doClick(){
	}
	

