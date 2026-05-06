	function getGrid(){
		var qemDTO = {};
		qemDTO.aac001=document.all.aac001.value;
		qemDTO.aae030=document.all.aae030.value;
		qemDTO.aae031=document.all.aae031.value;
		qemDTO.aaz107=document.all.aaz107.value;
  		getGridInfo(qemDTO,getGridInfoSuccess,null); 
	}
	
	function getGridInfoSuccess(response){
  		var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){		
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.eac001=(response.data[i])[0];
  			gridData[i].data.aac003=(response.data[i])[1];
  			gridData[i].data.aka130=(response.data[i])[2];
  			gridData[i].data.akc021=(response.data[i])[3];
//  			gridData[i].data.ekc005=(response.data[i])[4];
  			gridData[i].data.aae030=(response.data[i])[4];
  			gridData[i].data.aae031=(response.data[i])[5];
  			gridData[i].data.aaz217=(response.data[i])[6];
  			gridData[i].data.aaz216=(response.data[i])[7]; 			
  			gridData[i].data.ake039=(response.data[i])[10];
  			gridData[i].data.akc264=(response.data[i])[8];
  			gridData[i].data.aka151=(response.data[i])[9];
  		} 
		gridStore.removeAll();
  		gridStore.add(gridData);
  	}
  	
  	function doDbClick(){
		var grid=Ext.getCmp('grid');
		var record=grid.getSelectionModel().getSelections()[0];
		var aaz216;
    	aaz216=record.data.aaz216;
    	document.all.aaz216.value=aaz216;
    	document.all.aaz217.value=record.data.aaz217;
    	document.all.aac003.value=record.data.aac003;
    	document.all.eac001.value=record.data.eac001;
    	if(aaz216!=""){ 
			queryGrid1Info(aaz216,queryGrid1InfoSuccess,null);
		}
	}
	
	function queryGrid1InfoSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){		
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.ake006=(response.data[i])[0];
  			grid1Data[i].data.aka074=(response.data[i])[1];
  			grid1Data[i].data.aka068=(response.data[i])[2];
  			grid1Data[i].data.akc226=(response.data[i])[3];
  			grid1Data[i].data.aae019=(response.data[i])[4];
  			grid1Data[i].data.aka069=(response.data[i])[5];
  			grid1Data[i].data.akc228=(response.data[i])[6];
//  			grid1Data[i].data.eke006=(response.data[i])[7]; 			
//  			grid1Data[i].data.eke008=(response.data[i])[8];
  			grid1Data[i].data.akc268=(response.data[i])[7];
  			grid1Data[i].data.eke022=(response.data[i])[8];
//  			grid1Data[i].data.aaz231=(response.data[i])[11];
  			grid1Data[i].data.费用分组=0;
  		}  
		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	}
  	
  	function checkRetrieAdminAudit(response)
    {	
    	odin.ext.getCmp('grid').store.removeAll();
    	odin.ext.getCmp('grid1').store.removeAll();
    	odin.ext.getCmp('grid2').store.removeAll();
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    	var aac003;
    	aac003=response.aac003;
    	document.all.aac003.value=aac003;
    }
    
    function count(){	
    	if(document.all.aaz217.value==""){
    		alert("请先双击选择数据！")
    		return;
    	}	
		var grid2 = Ext.getCmp('grid2');
		grid2.show();
		var mygroupBox = Ext.getCmp('mygroupBox');
		mygroupBox.show();
		var aaz217=document.all.aaz217.value;				
		var mrriDTO={};
		
		mrriDTO.aaz217=aaz217;
		doCount(mrriDTO,doSuccess,null); 	
	
	}
	
	function doSuccess(response){
		//if(response.data.flag=='-1'){
		//	alert("已存在该报销记录");
		//	odin.reset();
		//	return false;
		//}
		var grid2Store=Ext.getCmp("grid2").store;
		var akb081 = 0;
		var eke060 = 0;
		var ake051 = 0;
		var akc264 = 0;
		var aka151 = 0;
		var eke020 = 0;
		var akc228 = 0;
		var elc007 = 0;
		var akb067 = 0;
  		var grid2Data=new Array(response.data.queryList.length);
  		for(var i=0;i<response.data.queryList.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.eke034=response.data.queryList[i].eke034;
  			grid2Data[i].data.eka014=response.data.queryList[i].eka014;
  			grid2Data[i].data.eke031=response.data.queryList[i].eke031;
  			grid2Data[i].data.eke032=response.data.queryList[i].eke032;
  			grid2Data[i].data.aae185=response.data.queryList[i].aae185;
  			grid2Data[i].data.aae013=response.data.queryList[i].aae013;	
  		}		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		
  		for(var i=0;i<response.data.kci5List1.length;i++){
  			akb081 = akb081 +response.data.kci5List1[i].akb081;
  			eke060 = eke060 +response.data.kci5List1[i].eke060;
  			ake051 = ake051 +response.data.kci5List1[i].ake051;
  			akc264 = akc264 +response.data.kci5List1[i].akc264;
  			aka151 = aka151 +response.data.kci5List1[i].aka151;
  			eke020 = eke020 +response.data.kci5List1[i].eke020;
  			akc228 = akc228 +response.data.kci5List1[i].akc228;
  			elc007 = elc007 +response.data.kci5List1[i].elc007;
  			akb067 = akb067 +response.data.kci5List1[i].akb067;
  		}
  		document.all.akb081.value=akb081; 
  		document.all.eke060.value=eke060;
  		document.all.ake051.value=ake051;
  		document.all.akc264.value=akc264;
  		document.all.aka151.value=aka151;
  		document.all.eke020.value=eke020;
  		document.all.akc228.value=akc228;
  		document.all.elc007.value=elc007; 
  		document.all.akb067.value=akb067;
  		
  		document.all.aae019_t.value=response.data.aae019_t;
  		document.all.aae019_d.value=response.data.aae019_d;
  		document.all.aae019_b.value=response.data.aae019_b;
  		document.all.aae019_z.value=response.data.aae019_z;
  		document.all.aae019_l.value=response.data.aae019_l;
  		document.all.aae019_g.value=response.data.aae019_g;
  		document.all.aaz216.value=response.data.aaz216;
  		alert("计算完成");
  		document.all.baocun.value = 0;
  	}
  	
  	function save(){
  		if(document.all.baocun.value == 1 ){
				alert("不能重复保存");
				return;
			} 
        odin.submit(document.RetiredTwoTimeReimbursementForm,doSuccess1,null);  
	}
	function doSuccess1(response){
  		alert("保存成功");
  		document.all.baocun.value = 1;
  		odin.ext.getCmp('grid1').store.removeAll();
  		setTimeout(Ext.getCmp('grid2').hide(),100);
  		setTimeout(Ext.getCmp('mygroupBox').hide(),100);
  		document.all.aaz217.value="";
  		getGrid();
  		odin.billPrint("YW03010017","","JZID "+response.data.aaz216,true);
  		
  	}
  	
  	function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			checkAae030(obj);
		}
   }
   
   function doTab(obj){
		if(window.event.keyCode == "0x09"){
			checkAae031(obj);
		}
   }
   
   function checkAae030(obj){
        var ake010_str=document.all.aae030.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae030.value="";
        }
    }
    
    function checkAae031(obj){
        var ake010_end=document.all.aae031.value;
        if(controlDate(obj,ake010_end.length)==false){
        	document.all.aae031.value="";
        }
    }

