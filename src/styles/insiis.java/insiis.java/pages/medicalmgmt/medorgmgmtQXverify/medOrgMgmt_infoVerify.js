
	function cancel(){
		window.close();
	}
	function getAaz107Success(response){
		return false;
	}
	function getAaz107Fail(response){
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
	function akb020(){
		var akb020 = document.all.akb020.value;
		getAaz107(akb020,getAaz107Success,getAaz107Fail,null,null);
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
	
	
	
	

