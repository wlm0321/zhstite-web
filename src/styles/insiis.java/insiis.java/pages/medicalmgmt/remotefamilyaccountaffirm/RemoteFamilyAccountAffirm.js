	
	//清空按钮
	function clear(){
		odin.reset();
	}
	
	function query(){
		if(document.all.aac003.value == "" || document.all.aac003.value == null||document.all.aae135.value == "" || document.all.aae135.value == null){
			alert("请输入被绑定人!");
		} else {
			var aac003 = document.all.aac003.value;
			var aae135 = document.all.aae135.value;
			var aae100 = document.all.aae100.value;
//			checkBeBoundPeople(aac001,checkBeBoundPeopleSuccess,null);
			queryBoundInfo(aae135,aac003,aae100,queryBoundInfoSuccess,null);
		}
	}
	
	function queryverify(){
		
			var aac003 = document.all.aac003.value;
			var aae135 = document.all.aae135.value;
//			checkBeBoundPeople(aac001,checkBeBoundPeopleSuccess,null);
			queryBoundInfo1verify(aae135,aac003,queryBoundInfoSuccess,null);
		
	}
	
	function doSelect (response){	
		
	    if(document.all.aac003.value == "" || document.all.aac003.value == null||document.all.aae135.value == "" || document.all.aae135.value == null){
			alert("请先输入被绑定人!");
     	 } else {
     	 	var aac003 = document.all.aac003.value;
			var aae135 = document.all.aae135.value;
     	 	var aac002 = response.aac001;
     	 	
			checkBoundPeople(aae135,aac003,aac002,checkBoundPeopleSuccess,null);
     	 	
     	 }
     	 
	 }
	 
	 function doSelect1 (response){	
     	 	var aac003 = document.all.aac003.value;
			var aae135 = document.all.aae135.value;
     	 	var aac002 = response.aac001;
     	 	
			checkBoundPeople(aae135,aac003,aac002,checkBoundPeopleSuccess,null);
	 }
	 
	 function queryBoundInfoSuccess(response){
	 	var gridStore=Ext.getCmp("grid").store;
		gridStore.removeAll();
		if (response.data.kd02.length>0) {
			var rs=new Array(response.data.kd02.length);
			for(i=0;i<response.data.kd02.length;i++){
				rs[i]=new Ext.data.Record({});
				rs[i].data.aaz220=response.data.kd02[i][0].aaz220;
				//rs[i].data.aac001=response.data.kd01[i][1].aac001;
				//rs[i].data.eac001=response.data.kd02[i][1].eac001;
				rs[i].data.aaa170=response.data.kd02[i][0].aaa170;
				rs[i].data.aae005=response.data.kd02[i][0].aae005;
				rs[i].data.aac003=response.data.kd02[i][0].aac003;
				rs[i].data.aae135=response.data.kd02[i][0].aae135;
				rs[i].data.aac002=response.data.kd02[i][1].aac001;
				rs[i].data.eac002=response.data.kd02[i][1].eac001;
				rs[i].data.aac004=response.data.kd02[i][1].aac003;
				rs[i].data.aae136=response.data.kd02[i][1].aae135;
				rs[i].data.aae100=response.data.kd02[i][0].aae100;
				rs[i].data.aae013=response.data.kd02[i][0].aae013;
				rs[i].data.aae011=response.data.kd02[i][0].aae011;
				rs[i].data.aae036=odin.Ajax.formatDate(response.data.kd02[i][0].aae036);
				rs[i].data.aae014=response.data.kd02[i][0].aae014;
				rs[i].data.aae015=odin.Ajax.formatDate(response.data.kd02[i][0].aae015);
				rs[i].data.aae016=response.data.kd02[i][0].aae016;;
				if(rs[i].data.aae016=='0'){
			   		rs[i].data.ywlx = "新增";
			   	}else if(rs[i].data.aae016=='4'){
			   		rs[i].data.ywlx = "修改";
			   	}else if(rs[i].data.aae016=='5'){
			   		rs[i].data.ywlx = "删除";
			   	}
			}
			gridStore.add(rs);
		}
	}
	
	function checkBeBoundPeopleSuccess(response){
		//document.all.aac001.value=response.data.aac001;
		document.all.aac003.value=response.data.aac003;
		document.all.aae135.value=response.data.aae135;
	}
	
	function checkBoundPeopleSuccess(response){
		document.all.aac002.value=response.data.aac001;
		document.all.eac002.value=response.data.eac001;
		document.all.aac004.value=response.data.aac003;
		document.all.aae136.value=response.data.aae135;
	}
	
	function doClick(grid,rowIndex,e){
		var gridStore=Ext.getCmp("grid").store;
		document.all.aac002.value=gridStore.data.itemAt(rowIndex).get('aac002');
		document.all.aac003.value=gridStore.data.itemAt(rowIndex).get('aac003');
		document.all.aae135.value=gridStore.data.itemAt(rowIndex).get('aae135');
		document.all.aae005.value=gridStore.data.itemAt(rowIndex).get('aae005');
		document.all.aae013.value=gridStore.data.itemAt(rowIndex).get('aae013');
		//document.all.aaa170.value=gridStore.data.itemAt(rowIndex).get('aaa170');
		odin.setSelectValue("aaa170",gridStore.data.itemAt(rowIndex).get('aaa170')); 
		document.all.eac002.value=gridStore.data.itemAt(rowIndex).get('eac002');
		document.all.aac004.value=gridStore.data.itemAt(rowIndex).get('aac004');
		document.all.aae136.value=gridStore.data.itemAt(rowIndex).get('aae136');
	}
	
	function addAffirm(){
		if(document.all.aac003.value != "" && document.all.aac003.value != null 
			&& document.all.aae135.value != "" &&  document.all.aae135.value != null 
			&& document.all.aac002.value != null && document.all.aac002.value != ""){
			document.all.flag.value="1";
			odin.submit(document.all.thisForm,savesuccess,null);
		}
		else{
			alert("请选择人员!");
		}
	}
	
	function cancelAffirm(){
		if(document.all.aac003.value != "" && document.all.aac003.value != null 
			&& document.all.aae135.value != "" &&  document.all.aae135.value != null 
			&& document.all.aac002.value != null && document.all.aac002.value != ""){
			document.all.flag.value="2";
			odin.submit(document.all.thisForm,savesuccess,null);
		}
		else{
			alert("请选择人员!");
		}
	}
	
	function saveAffirm(){
		if(document.all.aac003.value != "" && document.all.aac003.value != null 
			&& document.all.aae135.value != "" &&  document.all.aae135.value != null 
			&& document.all.aac002.value != null && document.all.aac002.value != ""){
			document.all.flag.value="3";
			odin.submit(document.all.thisForm,savesuccess,null);
		}
		else{
			alert("请选择人员!");
		}
	}
	
	function savesuccess(){
		alert("保存成功");
		odin.reset();
	}
	 
	 function audit(){
	var store = odin.ext.getCmp('grid').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid");
			document.all.auditFlag.value="1";
			odin.submit(document.all.RemoteFamilyAccountAffirmForm1,auditsuccess,null);
	  	}
}

function auditsuccess(response){
	alert("审核成功!");
	odin.reset();
	 
}

function audit1(){
	var store = odin.ext.getCmp('grid').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid");
			document.all.auditFlag.value="2";
			odin.submit(document.all.RemoteFamilyAccountAffirmForm1,auditsuccess,null);
	  	}
}

//打印
function doSavenew(){
	var store = odin.ext.getCmp('grid').store;
	//var check = false;
	var a = 0;
	for(i=0;i<store.getCount();i++){
		var rs = store.getAt(i);
		if(rs.get('check')==true){
			var aaz220 = rs.get("aaz220");
			a++;
			odin.billPrint("JX03010077","","aaz220 "+ aaz220,true);
		}
	}
	if(a==0){
		alert("请勾选打印内容");
 			return;
	}
}

	 
	 

