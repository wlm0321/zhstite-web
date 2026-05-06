
	function cancel(){
		window.close();
	}
	function getAac001Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.aac003=response.data[i].aac003;
			grid1Data[i].data.aae135=response.data[i].aae135;
			grid1Data[i].data.eae003=response.data[i].eae003;
			grid1Data[i].data.aae019=response.data[i].aae019;
			
		}
		grid1Store.removeAll();
		grid1Store.add(grid1Data);
	}
	function getAac001Fail(response){
	}
	
	function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa027','EAE056',null,filter);
		odin.setSelectValue("aaa027","");
	}
	function changeTimebeg(obj){
	  	var aae030=document.all.aae030.value;
	  	if(aae030!=""&&controlDate(obj,aae030.length)==false){
			document.all.aae030.value="";
	  		return false;
		}
	}
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	function doTime(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
	}
	function doAae031(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
	} 
	function eae003(){
		var aac001 = document.all.aac001.value;
		//alert("1234");
		getEae003(aac001,getAac001Success,getAac001Fail);
	}
	function getPersonTypeInfoSuccess(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eae020=(response.data[i])[0];
			grid1Data[i].data.aaa138=(response.data[i])[1];
			grid1Data[i].data.ekf006=(response.data[i])[2];
			grid1Data[i].data.aae100=(response.data[i])[3];
			grid1Data[i].data.akb020=(response.data[i])[4];
			grid1Data[i].data.aae030=(response.data[i])[5];
			if((response.data[i])[3] == 1){
				grid1Data[i].data.check = true;
			}else{
				grid1Data[i].data.check = false;
			}
		}
		grid1Store.removeAll();
		grid1Store.add(grid1Data);
	}
	
	function findPersonTypeInfoSuccess(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eae020=(response.data[i])[0];
			grid1Data[i].data.aaa138=(response.data[i])[1];
			grid1Data[i].data.ekf006=(response.data[i])[2];
			grid1Data[i].data.aae100=(response.data[i])[3];
			grid1Data[i].data.akb020=(response.data[i])[4];
			grid1Data[i].data.aae030=(response.data[i])[5];
			grid1Data[i].data.aaz109=(response.data[i])[6];
			if((response.data[i])[3] == 1){
				grid1Data[i].data.check = true;
			}else{
				grid1Data[i].data.check = false;
			}
		}  		
		grid1Store.removeAll();
		grid1Store.add(grid1Data);
	}
	function getPersonTypeInfoFail(){
		
	}
	function querySuccess(response){
		document.all.akb020.value = response.data[0].akb020;
		document.all.aae044.value = response.data[0].aae044;
		document.all.aka020.value = response.data[0].aka020;
		document.all.aka021.value = response.data[0].aka021;
		odin.setSelectValue("aaa161",response.data[0].aaa161);
		odin.setSelectValue("akb022",response.data[0].akb022);
		odin.setSelectValue("akb024",response.data[0].akb024);
		odin.setSelectValue("akb025",response.data[0].akb025);
		odin.setSelectValue("akb026",response.data[0].akb026);
		document.all.akb027.value = response.data[0].akb027;
		odin.setSelectValue("aka101",response.data[0].aka101);
		document.all.aae030.value = response.data[0].aae030;
		if(response.data[0].aae031 == 0){
			document.all.aae031.value = "";
		}
		document.all.aae004.value = response.data[0].aae004;
		document.all.aae005.value = response.data[0].aae005;
		document.all.aae159.value = response.data[0].aae159;
		document.all.aae007.value = response.data[0].aae007;
		document.all.akf003.value = response.data[0].akf003;
		document.all.aae006.value = response.data[0].aae006;
		document.all.aaz107.value = response.data[0].aaz107;
		document.all.aae013.value = response.data[0].aae013;
		odin.setSelectValue("aaa162",response.data[0].aaa162);
		odin.setSelectValue("aae100",response.data[0].aae100);
		var queryKf04DTO = {};
			queryKf04DTO.aaz107 = response.data[0].aaz107;
		queryKf04(queryKf04DTO,queryKf04Success,null);
	}
	
	function queryKf04Success(response){
		for(var i=0;i<response.data.length;i++){
			if((response.data[i]).eka024 == "1" && (response.data[i]).aaa138 == "12"){
				if((response.data[i]).aae100 == "1"){
					document.all.cbyw[0].checked = true;
				}else{
					document.all.cbyw[0].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "1" && (response.data[i]).aaa138 == "21"){
				if((response.data[i]).aae100 == "1"){
					document.all.cbyw[1].checked = true;
				}else{
					document.all.cbyw[1].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "1" && (response.data[i]).aaa138 == "16"){
				if((response.data[i]).aae100 == "1"){
					document.all.cbyw[2].checked = true;
				}else{
					document.all.cbyw[2].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "1" && (response.data[i]).aaa138 == "17"){
				if((response.data[i]).aae100 == "1"){
					document.all.cbyw[3].checked = true;
				}else{
					document.all.cbyw[3].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "1" && (response.data[i]).aaa138 == "71"){
				if((response.data[i]).aae100 == "1"){
					document.all.cbyw[4].checked = true;
				}else{
					document.all.cbyw[4].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "2" && (response.data[i]).aaa138 == "12"){
				if((response.data[i]).aae100 == "1"){
					document.all.nbyw[0].checked = true;
				}else{
					document.all.nbyw[0].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "2" && (response.data[i]).aaa138 == "21"){
				if((response.data[i]).aae100 == "1"){
					document.all.nbyw[1].checked = true;
				}else{
					document.all.nbyw[1].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "2" && (response.data[i]).aaa138 == "16"){
				if((response.data[i]).aae100 == "1"){
					document.all.nbyw[2].checked = true;
				}else{
					document.all.nbyw[2].checked = false;
				}	
			}
			if((response.data[i]).eka024 == "2" && (response.data[i]).aaa138 == "71"){
				if((response.data[i]).aae100 == "1"){
					document.all.nbyw[3].checked = true;
				}else{
					document.all.nbyw[3].checked = false;
				}	
			}
		}
	}
	
	function doSave(){
		var ekf005s=document.all.ekf005s.value;
		if(ekf005s==""||ekf005s==null){
			alert("请选择医院主从关系");
			return false;
		}
		else{
			var ekf005=document.all.ekf005.value;
			if(ekf005s=='2'){
				if(ekf005==""||ekf005==null){
					alert("如果是从医疗机构，必须选择一家主医疗机构！");
					return false;
				}
			}
			else{
				if(ekf005!=""&&ekf005!=null){
					alert("如果是主医疗机构，不需要选择主医疗机构！");
					return false;
				}
			}
		}
		odin.getGridJsonData("grid1");
		odin.submit(document.MedOrgMgmInfoForm,doSaveSuccess,null);
	}
//	function doSave1(){
//		if(document.all.cbyw[0].checked == true){
//			document.all.cbyw1.value = 1;
//		}else{
//			document.all.cbyw1.value = 0;
//		}
//		if(document.all.cbyw[1].checked == true){
//			document.all.cbyw2.value = 1;
//		}else{
//			document.all.cbyw2.value = 0;
//		}
//		if(document.all.cbyw[2].checked == true){
//			document.all.cbyw3.value = 1;
//		}else{
//			document.all.cbyw3.value = 0;
//		}
//		if(document.all.cbyw[3].checked == true){
//			document.all.cbyw4.value = 1;
//		}else{
//			document.all.cbyw4.value = 0;
//		}
//		if(document.all.cbyw[4].checked == true){
//			document.all.cbyw5.value = 1;
//		}else{
//			document.all.cbyw5.value = 0;
//		}
//		if(document.all.nbyw[0].checked == true){
//			document.all.nbyw1.value = 1;
//		}else{
//			document.all.nbyw1.value = 0;
//		}
//		if(document.all.nbyw[1].checked == true){
//			document.all.nbyw2.value = 1;
//		}else{
//			document.all.nbyw2.value = 0;
//		}
//		if(document.all.nbyw[2].checked == true){
//			document.all.nbyw3.value = 1;
//		}else{
//			document.all.nbyw3.value = 0;
//		}
//		if(document.all.nbyw[3].checked == true){
//			document.all.nbyw4.value = 1;
//		}else{
//			document.all.nbyw4.value = 0;
//		}
//	    odin.submit(document.MedOrgMgmInfoForm,doSaveSuccess,null);
//	}
	function doSaveSuccess(){
		alert("保存成功！");
		window.returnValue="1111";
	}
	function doPrint(){
		window.close();
		window.returnValue="1111";
	}
	
	function queryKf04(momdto,succfun,failfun){
	  var ODA_TRANSMIT_OBJECT = {};
	  ODA_TRANSMIT_OBJECT.momdto = momdto;
	  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/QueryKf04Action.do?method=queryKf04',
		  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
	}
	
	function getIme1(){
		var ekz021;
		ekz021=document.all.aae044.value;
		if(ekz021!=""){ 
			getIme(ekz021,getImeSuccess,null);
		}
	}
	    
	function getImeSuccess(response){
	    document.all.aka020.value=response.data.aka020;
	    document.all.aka021.value=response.data.aka021;		
	}
	
	
	
	

