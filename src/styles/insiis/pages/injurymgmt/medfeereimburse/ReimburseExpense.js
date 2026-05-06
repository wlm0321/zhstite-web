  	function getAka035(){
		var oiDTO = {};
		alert(document.all.aka130.value);
		if(document.all.aka130.value=='15'){
			alert(document.all.aka130.value);
  		//getAka035KeyAndValue(oiDTO,getAka035KeyAndValueSuccess,null); 
	}
  	}
	function getAka035KeyAndValueSuccess(response){
       for(var i=0;i<response.data.length;i++){
  odin.reSetSelectData('saka120',response.data);
	    odin.setSelectValue('saka120',response.data[i].value);  
	   }  
    }
  	
  	function getInfo(record,index){
		document.all.jbbm.value=record.get('key');
		document.all.aka120.value=record.get('value');  
	}
	function getInfo1(record,index){
		document.all.aaz107.value=record.get('key');
		document.all.akb020.value=record.get('value');  
		/**
		 * 本地外地医院的区别提示
		 */
		 if(document.all.aka130.value=='23'||document.all.aka130.value=='24'||document.all.aka130.value=='25'||document.all.aka130.value=='13'||document.all.aka130.value=='14'){
		 	if(document.all.aaz107.value<20000){
		 		alert("外地就医，不能输本地医院！");
		 	}
		 }
		 if((document.all.aka130.value=='21')||(document.all.aka130.value=='16')||(document.all.aka130.value=='17')){
		 	if(document.all.aaz107.value>20000){
		 		alert("本地就医，不能输外地医院！");
		 	}
		 }
	}
  	
  	function queryQualification1(obj){
//  		var start1=document.all.aae031.value;
//		if(controlDate(obj,start1.length)==false){
//        	document.all.aae031.value="";
//       	}
//  		var startDate=document.all.aae030.value;
//		var endDate=document.all.aae031.value;
//		var date=new Date();
//		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
//		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
//		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
//		if((endDate!="")&&(endDate>sysdate)){
//			alert("不能大于今天");
//			document.all.aae031.value="";
//			return;
//			}
//		if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
//			alert("结束时间不能小于开始时间!");
//			document.all.aae031.value="";
//			return;
//			}
//			if(document.all.aac001.value==""){
//				alert("请先选择人员!");
//				return;
//			}
//		var aac001=document.all.aac001.value;
//		var aae031=document.all.aae031.value;
//		var mrriDTO = {};
//		mrriDTO.cnb="c";
//		mrriDTO.aac001=document.all.aac001.value;
//  		mrriDTO.aae031=document.all.aae031.value;
//  		mrriDTO.aae030=document.all.aae030.value;
//  		queryQualification(mrriDTO,queryQualificationSuccess,null); 
//  		var person = {};
//		person.aac001 = document.all.aac001.value;
//		person.eae020 = document.all.eae020.value; //医保大险种
//		person.aae031 = document.all.aae031.value.toString().replace(/(-)/g,"");
//		//personSelected(person);		
  	}
  	
  	function queryQualificationSuccess(response){
  		if(response.data.cnbbj==-1){
  			alert("该人员没有参加基本医疗，不能报销");
  			return;
  		}
  		document.all.akc021.value=response.data.akc021;
  		document.all.eae020.value=response.data.eae020;
  		var aka130=document.all.aka130.value;
	    var aac001=document.all.aac001.value;
	    var aae031=document.all.aae031.value;
	    var aae030=document.all.aae030.value;
	    var qemDTO = {};
	    qemDTO.aka130=aka130;
	    qemDTO.aac001=aac001;
	    qemDTO.aae031=aae031;
	    qemDTO.aae030=aae030;
  	}
  	
  	function checkMedReiRegSuccess(response){
  		var aka130=document.all.aka130.value;
		if(response.data.flag=='-1'){
			alert("此人不存在有效登记记录");
			odin.reset();
		}
		if(aka130=='23'||aka130=='25'||aka130=='24'||aka130=='21'){
			if(response.data.eke052==0){
				document.all.eke052.value=1;
			}else{
				document.all.eke052.value=response.data.eke052;
			}
	   	} 
	}
  	
  	function openHospitalInfoCommonQuery(){
  		alert(111111111111111111111);
  	    var aac001=document.all.aac001.value;
  	    var aka130=document.all.aka130.value;
  	    var aae031=document.all.aae031.value;
  	    alert(1111);
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&c=0",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");		
		if(rs){
			alert(111);
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("sakb020",rs.aae044);
		}	
	}
  		
  	function checkRetrieAdminAudit(response)
  	 
    {   
 
    	odin.formClear(document.ReiExpForm4);
    	odin.ext.getCmp('grid1').store.removeAll();
    	odin.ext.getCmp('grid2').store.removeAll();
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    //	document.all.eke082.value="0"; 年龄标记
    	document.all.aaz217.value="1";
    	document.all.aaz218.value="1";
    	var aac003;
    	aac003=response.aac003;
    	document.all.daying.value=0;
    	document.all.aac003.value=aac003;
    	var mrriDTO = {};
    	mrriDTO.cnb="c";  
    	mrriDTO.aac001=aac001;
    	 
		checkPeople(mrriDTO,checkPeopleSuccess,null);
    }    
       
    function checkPeopleSuccess(response){
       // if(response.data.hmd==-1){
       // 	if(!confirm(response.data.hmdmg+"\n"+"继续报销点 “确定”")){
        //		odin.reset();
	    //  		return;	  
	    //	}
       // }   	
 
       
      if(response.data.queryList.length<=0){   
     //	if(response.data.queryList.length<=0){ 
     
    		document.all.aaz217.value="1";
    		document.all.aaz218.value="1";
		}else{
			 
  			/*if(!confirm("该人员有审核未通过的报销信息！"+"\n"+"执行修改点 “确定”")){
  				document.all.aaz217.value="1";
	      		return;	  
	    	}*/
  			//confirm("jixu");
  			
  			var rs=window.showModalDialog(contextPath+"/pages/common/ReimburseSelect.jsp",response.data.queryList,"help:no;status:no;dialogWidth:34;dialogHeight:19");
			if(rs){
				//ir=response.data[rs];
				 
				document.all.aaz217.value=rs.aaz217;
			
				document.all.aaz218.value=rs.aaz218;
			 
			 
				var aaz217=document.all.aaz217.value;
				if(aaz217!=""){
				    findRegInfo(aaz217,findRegInfoSuccess,null);
				}
			}
  			/*var grid2 = Ext.getCmp('grid2');
			grid2.show();
			var mygroupBox = Ext.getCmp('mygroupBox');
			mygroupBox.show();
            document.all.aaz217.value=response.data.aaz217;
            document.all.aaz216.value=response.data.aaz216;
            document.all.akc021_s.value=response.data.aaa103;
            document.all.akc021.value=response.data.akc021;
            //odin.setSelectValue("akc021",response.data.akc021);
            if(response.data.eke053==1){ 
    			document.all.eke053.checked=true;
    			document.all.prepayFlag.value="1";
			}
	  		else{
	            document.all.eke053.checked=false;
	            document.all.prepayFlag.value="0";
	        }
			var aaz217=document.all.aaz217.value;
			if(aaz217!=""){
			    findRegInfo(aaz217,findRegInfoSuccess,null);
			}*/
        }	
  //      if(response.data.jcbh == "1"){
   //     	alert("该人员"+response.data.aae235+"到"+response.data.aae236+"存在一笔"+response.data.akb081+"元稽查驳回！请操作员先确认，再继续报销！");
  //      }	
	}
	
	function findRegInfoSuccess(response){
		 
		var grid2 = Ext.getCmp('grid2');
		grid2.show();
		var mygroupBox = Ext.getCmp('mygroupBox');
		mygroupBox.show();
	
           document.all.aaz217.value=response.data.aaz217;
           document.all.aaz216.value=response.data.aaz216;
       
       //    document.all.akc021_s.value=response.data.aaa103;
          document.all.akc021.value=response.data.akc021;
       
           //odin.setSelectValue("akc021",response.data.akc021);
        //   if(response.data.eke053==1){ 
   		//	document.all.eke053.checked=true;
   		//	document.all.prepayFlag.value="1";
		//}
  	//	else{
       //     document.all.eke053.checked=false;
      //      document.all.prepayFlag.value="0";
      //  }
		document.all.aae030.value=response.data.aae030;
		document.all.aae031.value=response.data.aae031;
		//document.all.eke082.value=response.data.eke082;
	
		odin.setSelectValue("aka130",response.data.aka130);
	 	odin.setSelectValue("saka120",response.data.ekc005);
 
		odin.setSelectValue("sakb020",response.data.aae044);

		document.all.aka120.value=response.data.ekc005;
		document.all.jbbm.value=response.data.akc196;
		document.all.akb020.value=response.data.aae044;
		document.all.akc190.value=response.data.akc190;
	
		document.all.aka078.value=response.data.aka078;
		odin.setSelectValue("ake023",response.data.akf001);
		document.all.ake002.value=response.data.ake002;
		document.all.aaz107.value=response.data.aaz107;
		
		document.all.aaz231.value=response.data.aaz231;
		document.all.ake008.value=response.data.ake008;
		
		document.all.aaz267.value=response.data.aaz267;
		
		//document.all.aaz267.value=response.data.aaz267;
		document.all.ake020.value=response.data.ake020;
		
		document.all.eke052.value=response.data.eke052;
		
		 
		document.all.ake013.value=response.data.ake013;
		odin.setSelectValue("ekz013",response.data.ekz013);
		document.all.eke009.value=response.data.eke009;
		document.all.ake008.value=response.data.ake008;
		document.all.ake020.value=response.data.ake020;
		  if(response.data.eke067==1){ 
    			document.all.eke067.checked=true;//因公出差
    		//	document.all.prepayFlag.value="1";
			}
	  		else{
	            document.all.eke067.checked=false;
	      //      document.all.prepayFlag.value="0";
	        }
		
		var aaz217=document.all.aaz217.value;
		var aae030=document.all.aae030.value;
		var aae031=document.all.aae031.value;
		var akc021=document.all.akc021.value;
	
		
		
		var qemDTO = {};
		qemDTO.aaz217=aaz217;
		qemDTO.aae030=aae030;
		qemDTO.aae031=aae031;
		qemDTO.akc021=akc021;
		
		findRecListInfo(qemDTO,findRecListInfoInfoSuccess,null);
	}
	
	function findRecListInfoInfoSuccess(response){
	 
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aka020=response.data[i].ake006;
  			grid1Data[i].data.aka074=response.data[i].aka074;	
  			grid1Data[i].data.aka052=response.data[i].aka067;
  			grid1Data[i].data.aka068=response.data[i].aka068;	
  			grid1Data[i].data.akc226=response.data[i].akc226;
  			grid1Data[i].data.aae019=response.data[i].aae019;
  	        grid1Data[i].data.djxe=response.data[i].djxe;//
  			grid1Data[i].data.zfbl=response.data[i].zfbl;
  			grid1Data[i].data.zffy=response.data[i].zffy;
  		//	grid1Data[i].data.jkzfbl=response.data[i].jkzfbl;
  			grid1Data[i].data.eke010=response.data[i].eke010;
  		//	grid1Data[i].data.jkzffy=response.data[i].jkzffy;
  			grid1Data[i].data.aka070=response.data[i].aka070;
  			grid1Data[i].data.eke022=response.data[i].eke022;
  			//grid1Data[i].data.eke023=response.data[i].eke023;
  			//grid1Data[i].data.eke024=response.data[i].eke024;
  			grid1Data[i].data.akc268=response.data[i].akc268;
  	    	grid1Data[i].data.aaz231=response.data[i].aaz231;//
  			grid1Data[i].data.aka063=response.data[i].aka063;
  			grid1Data[i].data.aka065=response.data[i].aka065;
  			grid1Data[i].data.ake003=response.data[i].ake003;
  			grid1Data[i].data.ake007=response.data[i].ake007;
  	//嘉兴新加
  		grid1Data[i].data.ake001=response.data[i].ake001;
  		grid1Data[i].data.aae013=response.data[i].aae013;
  		
  			grid1Data[i].data.费用分组=0;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	
		var aaz217=document.all.aaz217.value;
	 
		findPayListInfo(aaz217,findPayListInfoSuccess,null);
	}
	
	function findPayListInfoSuccess(response){
		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.eke034=response.data[i].eke034;
  			grid2Data[i].data.eka014=response.data[i].eka014;
  			grid2Data[i].data.eke031=response.data[i].eke031;
  			grid2Data[i].data.eke032=response.data[i].eke032;
  			grid2Data[i].data.aae185=response.data[i].aae185;
  			grid2Data[i].data.aae013=response.data[i].aae013;		
  		}  		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		
  		var aaz217=document.all.aaz217.value;
  		 
		findAcountInfo(aaz217,findAcountInfoSuccess,null);
	}
	
	function findAcountInfoSuccess(response){
	 
		var akb081 = 0;
		var eke060 = 0;
		var akc253 = 0;
		
		var akc264 = 0;
		var aka151 = 0;
		var eke020 = 0;
		// 
		var ake034 = 0;
		var ake036 = 0;
		var ake039 = 0;
		var ake029 = 0;
		var ake035 = 0;
		var ake043 = 0;
		var ake032 = 0;
		var eke024 = 0;
		var elc007 = 0;
		var ekb066 = 0;
		var ekb065 = 0;
		 
		
		
		 
		for(var i=0;i<response.data.kci5List1.length;i++){
			akb081 = akb081 +response.data.kci5List1[i].akb081;
  			eke060 = eke060 +response.data.kci5List1[i].eke060;
  			 
  			 
  			akc264 = akc264 +response.data.kci5List1[i].akc264;
  			akc253 = akc253 +response.data.kci5List1[i].akc253;
  			aka151 = aka151 +response.data.kci5List1[i].aka151;
  			eke020 = eke020 +response.data.kci5List1[i].eke020;
  		  ake034 = ake034+response.data.kci5List1[i].ake034;
		  ake036 = ake036+response.data.kci5List1[i].ake036;
		  ake039 = ake039+response.data.kci5List1[i].ake039;
		  ake029 = ake029+response.data.kci5List1[i].ake029;
		  ake035 = ake035+response.data.kci5List1[i].ake035;
		  ake043 = ake043+response.data.kci5List1[i].ake043;
		  ake032 = ake032+response.data.kci5List1[i].ake032;
		  eke024 = eke024+response.data.kci5List1[i].eke024;
		  elc007 = elc007+response.data.kci5List1[i].elc007;
		  ekb066 = ekb066+response.data.kci5List1[i].ekb066;
		  ekb065 = ekb065+response.data.kci5List1[i].ekb065;
  			
  			
  		}
  		document.all.akb081.value=akb081; 
  		document.all.eke060.value=eke060;
  		
  		document.all.akc253.value=akc253;
  		
  		document.all.akc264.value=akc264;
  		document.all.aka151.value=aka151;
  		document.all.eke020.value=eke020;
  		// 
		document.all.ake034.value = ake034;
		document.all.ake036.value = ake036;
		document.all.ake039.value = ake039;
		document.all.ake029.value = ake029;
		document.all.ake035.value = ake035;
		document.all.ake043.value = ake043;
		document.all.ake032.value = ake032;
		document.all.eke024.value = eke024;
		document.all.elc007.value = elc007;
		document.all.ekb066.value = ekb066;
		document.all.ekb065.value = ekb065;
	}
	
	
    
  	function getMedicineById1(record,index){
       
  		var aac001=document.all.aac001.value;
  		var akc021=document.all.akc021.value;
  		var eae020=document.all.eae020.value;
  		var aka130=document.all.aka130.value;
  		var aae031=document.all.aae031.value;
  		var aaz107=document.all.aaz107.value;
  		var aae030=document.all.aae030.value;
  		var aaz231=record.data.aaz231;	
  		var jbbm=document.all.jbbm.value;
  		var ake002;
    	ake002=record.data.ake002;
    	document.all.ake002.value=ake002;
    	var aaz231;
    	aaz231=record.data.aaz231;
    	document.all.aaz231.value=aaz231;
  		var eiDTO = {};
  		alert(document.all.jbbm.value);
  		eiDTO.jbbm=document.all.jbbm.value;
  		eiDTO.aac001=document.all.aac001.value;//
  		eiDTO.akc021=document.all.akc021.value;//
  		eiDTO.eae020=document.all.eae020.value;//医保小险种类型
  		eiDTO.aka130=document.all.aka130.value;//报销类型
  		eiDTO.aaz107=document.all.aaz107.value;//医疗机构ID
  		eiDTO.aae031=document.all.aae031.value;//结束时间
  		eiDTO.aae030=document.all.aae030.value;//开始时间
  		eiDTO.ake001=record.data.ake001;
  		getMedicineById(eiDTO,getMedicineByIdSuccess,'');
  		
  	}
  	
  	function getMedicineByIdSuccess(response){
     	var kc24ListStore=Ext.getCmp("grid1").store.data;
     	var kc24ListData=response.data;
     	var ake004=response.data.ake004;
     	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	rowItem.set('aka020',document.all.ake002.value);
     	rowItem.set('ake001',response.data.ake001);
  		rowItem.set('aka074',response.data.aka074);
  		rowItem.set('aka052',response.data.aka052);
  		rowItem.set('aka068',response.data.aka068);
  		rowItem.set('zfbl',response.data.aka069);
	  	rowItem.set('aaz231',response.data.aaz231);
	  	rowItem.set('djxe',response.data.djxe);
	  	rowItem.set('eke010',response.data.eke010);
	  	rowItem.set('aka063',response.data.aka063);
	  	rowItem.set('aka065',response.data.aka065);	
	  	rowItem.set('ake003',response.data.ake003);
	  	rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('eke023',0);
  		rowItem.set('eke024',0);
  		rowItem.set('费用分组',0);
       	rowItem.set('aka069',response.data.aka069);
  		rowItem.endEdit();
  	}
  	
  	function queryExpItem1(e){
  		var kc24ListStore=Ext.getCmp("grid1").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aka068_grid = rowData.get('aka068'); 
        var aka069_grid = rowData.get('aka069');
        var zfbl_grid = rowData.get('zfbl'); 
        var jkzfbl_grid = rowData.get('jkzfbl');
        var djxe_grid = rowData.get('djxe');
        if(field=='aka068'){
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',费用分组:0});
        }
       if(field=='akc226'||field=='aka068'){
       		var akc226_grid = rowData.get('akc226');
       		//if(djxe_grid=""){
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('aae019',akc226_grid*aka068_grid);
        	//	var a = akc226_grid*aka068_grid;
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('jkzffy',a*jkzfbl_grid);
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('zffy',(a*zfbl_grid)*(1-jkzfbl_grid));
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('eke022',(a*jkzfbl_grid)+((a*zfbl_grid)*(1-jkzfbl_grid)));
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	//}
       		if(djxe_grid==0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('jkzffy',odin.round(a*jkzfbl_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('zffy',odin.round((a*zfbl_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*zfbl_grid),4));
        		
        		
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('AKC228',odin.round((a*zfbl_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	}
			if(aka068_grid<=djxe_grid){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round((a*zfbl_grid),4));
        		var b = akc226_grid*aka068_grid;
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('jkzffy',odin.round(a*jkzfbl_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('zffy',odin.round((a*zfbl_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*zfbl_grid),4));
        		
        		
        	//kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*zfbl_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);    	}
        	if(aka068_grid>djxe_grid&&djxe_grid!=0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        	//	kc24ListStore.itemAt(document.all.rowId.value).set('jkzffy',odin.round(((akc226_grid*aka068_grid)-((aka068_grid-djxe_grid)*akc226_grid))*jkzfbl_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('zffy',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*zfbl_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*zfbl_grid+(aka068_grid-djxe_grid)*akc226_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',odin.round((aka068_grid-djxe_grid)*akc226_grid,4));
        	
        	}  		
  		}else{
            return;
        }
	}
	
	//function queryExpItemSuccess(response){
    // 	var kc24ListStore=Ext.getCmp("grid1").store.data;
    // 	var kc24ListData=response.data;
  	//	kc24ListStore.itemAt(document.all.rowId.value).set('aae019',response.data.aae019);
  	//	kc24ListStore.itemAt(document.all.rowId.value).set('zffy',response.data.zffy);
  	//	kc24ListStore.itemAt(document.all.rowId.value).set('jkzffy',response.data.jkzffy);
  	//	kc24ListStore.itemAt(document.all.rowId.value).set('eke022',response.data.eke022);	
  	//	kc24ListStore.itemAt(document.all.rowId.value).set('akc268',response.data.akc268);
  	//}
	
	function getRow(e){
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        //var aka068_grid = rowData.get('aka068'); 
        //var akc226_grid = rowData.get('akc226');
        //var akc226_grid = rowData.get('aka069');
        document.all.rowId.value=row;

	}
	
	function filterAka078(){
	   var aka130=document.all.aka130.value;
//	    if(aka130=='31'||aka130=='32'){
//  			odin.setDateReadOnly("aae031",false);
//  			 document.all.aae031.readOnly=false;
//  			document.all.aka078.value="0";
//  		}
	   if(aka130=='12'||aka130=='15'){
//	   	if(document.all.aac001.value==""){
//	   		document.all.aka130.value==""
//	  			alert("请先选择人员");
//	  			return;
//	  		}
	   		var date=new Date();
		    var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		    var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		    var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		    document.all.aae030.value=sysdate;
		    document.all.aae031.value=sysdate;
		    
		    odin.setDateReadOnly("aae031",true);
		    document.all.aae031.readOnly=true;
     		document.getElementById("div_table").style.display="block";
     		document.all.aka078.value="1";
    		var aac001=document.all.aac001.value;
			var aae031=document.all.aae031.value;
			var mrriDTO = {};
			mrriDTO.cnb="c";
			mrriDTO.aac001=document.all.aac001.value;
	  		mrriDTO.aae031=document.all.aae031.value;	
	  		
	   		queryQualification(mrriDTO,queryQualificationSuccess,null);
	   		return;
  		}
  		
  		else{
  			odin.setDateReadOnly("aae031",false);
  			document.all.aae031.readOnly=false;
			document.all.aka078.value="2";
		}
	}
	
	function doDiseaseSuccess(response){
		odin.setSelectValue("saka120",response.data.aka121);
		document.all.aka120.value=response.data.aka121;
		document.all.jbbm.value=response.data.aka120;
    }
	function getAaz267KeyAndValueSuccess(response){
        if(response.data.length == 0){
			odin.setSelectValue('aaz267','');
  			odin.ext.getCmp('aaz267_combo').disable(); 
  			alert("没有转外住院登记");
		}
   		if(response.data.length >= 1){
   			odin.reSetSelectData('aaz267',response.data);
   			odin.setSelectValue('aaz267',response.data[0].value);
   			if(document.all.aka130.value == '23'){
   				getEgressHospitalize(document.all.aaz267.value);
   			}
   		}
    }

	function time(obj){
		var start1=document.all.aae030.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae030.value="";
       	}
	   var startDate=document.all.aae030.value;
	   var date=new Date();
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			alert("不能大于今天!");
			document.all.aae030.value="";
		}
//		else{
//	   var aka130=document.all.aka130.value;
//	   if(aka130=='15'||aka130=='18'||aka130=='16'||aka130=='17'){
//    		document.all.aae031.value=document.all.aae030.value;
//    		var aac001=document.all.aac001.value;
//			var aae031=document.all.aae031.value;
//			var mrriDTO = {};
//			mrriDTO.aac001=document.all.aac001.value;
//	  		mrriDTO.aae031=document.all.aae031.value;
//		    mrriDTO.cnb="c";
//	  		queryQualification(mrriDTO,queryQualificationSuccess,null);
//  		}
//  		else{
//			return;
//        }
//        }	   
	}
	
	function save(){	
		var grid2 = Ext.getCmp('grid2');
		grid2.show();
		var mygroupBox = Ext.getCmp('mygroupBox');
		mygroupBox.show();
		 if(odin.getGridJsonData("grid1")==null){
		 		alert("请先选择明细!");
				return;
		 }
 
		var aka130=document.all.aka130.value;
		var aae030=document.all.aae030.value;
		var aae031=document.all.aae031.value;		
	//	var akc021_s=document.all.akc021_s.value;
		var aka120=document.all.aka120.value;	
		var jbbm=document.all.jbbm.value;	
		var akb020=document.all.akb020.value;		
		var akc190=document.all.akc190.value;		
		var ake023=document.all.ake023.value;		
	//	var ake024=document.all.ake024.value;		
		var ekz013=document.all.ekz013.value;
		var ake008=document.all.ake008.value;		
		var akc021=document.all.akc021.value;		
	//	var aae013=document.all.aae013.value;		
		var aac001=document.all.aac001.value;		
		var ake002=document.all.ake002.value;
		var aaz231=document.all.aaz231.value;		
		var aaz107=document.all.aaz107.value;		
		
		var aaz217=document.all.aaz217.value;
		var aaz218=document.all.aaz218.value;		
		var aka078=document.all.aka078.value;
		var aaz216=document.all.aaz216.value;
		var ake020=document.all.ake020.value;
	 
	 
		var aaz267=document.all.aaz267.value;
		
			var aaz218=document.all.aaz218.value;
		 
	 	if(document.all.eke067.checked==true){
 		document.all.prepayFlag.value="1"
 		 
	 	}else{
         document.all.prepayFlag.value="0";
         alert(document.all.prepayFlag.value);
         }
		var grid1Data=odin.getGridJsonData("grid1");		
		var mrriDTO={};
		
		mrriDTO.aka130=aka130;
		mrriDTO.aae030=aae030;
		mrriDTO.aae031=aae031;
		mrriDTO.aka120=aka120;
		mrriDTO.jbbm=jbbm;
		mrriDTO.akb020=akb020;
		mrriDTO.akc190=akc190;
		mrriDTO.ake023=ake023;
		mrriDTO.ekz013=ekz013;
		mrriDTO.ake008=ake008;
		mrriDTO.akc021=akc021;
		mrriDTO.eke067=document.all.prepayFlag.value;
		mrriDTO.aac001=aac001;
		mrriDTO.ake002=ake002;
		mrriDTO.aaz231=aaz231;
		mrriDTO.aaz107=aaz107;
		mrriDTO.aae044=document.all.sakb020.value;
		mrriDTO.aaz217=aaz217;
		mrriDTO.aaz218=aaz218;
		mrriDTO.eke082=document.all.eke082.value;
		mrriDTO.eke052=document.all.eke052.value
		mrriDTO.aka078=aka078;
		mrriDTO.aaz216=aaz216;
		mrriDTO.ake020=ake020;
		mrriDTO.aaz267=aaz267;
		mrriDTO.grid1Data=grid1Data;
		//嘉兴
		 mrriDTO.ekc005=document.all.aka120.value;
		 mrriDTO.akc196=document.all.jbbm.value;
		mrriDTO.eke009=document.all.eke009.value;
		mrriDTO.ake013=document.all.ake013.value;
		saveMedExpInf(mrriDTO,doSuccess,null); 	
		//odin.submit(document.ReiExpForm2,doSuccess,null); 
		//}else{
		//	return;
		//}		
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
  		document.all.aaz217.value=response.data.aaz217;
  		document.all.aaz216.value=response.data.aaz216;	
  		document.all.aaz218.value=response.data.aaz218;	
  		grid2Store.add(grid2Data);
  		 
  		findAcountInfoSuccess(response);
  		alert("计算完成");
  		document.all.jisuan.value = 1;
  	}
  	
  
	
	
  	function update1(){	 
  		if(document.all.baocun.value == 1 ){
				alert("不能重复保存");
				return;
			} 	
		if(document.all.jisuan.value != 1 ){
				alert("请先进行计算");
				return;
			} 	
        odin.submit(document.ReiExpForm4,doSuccess1,null);  
	}
	function doSuccess1(response){
  		alert("保存成功");
  		document.all.baocun.value = 1;
  		if(document.all.aka130.value=='15'||document.all.aka130.value=='18'){
  			odin.billPrint("YW03010004","","JZID "+response.data.aaz217,true);
  		}else{ 
  			odin.billPrint("YW03010001","","JZID "+response.data.aaz217,true);
  		}
  	}
  	

	function getEgressHospitalize(aaz267){
		getKc20(aaz267,getKc20Success,null);
	}
	
	function getKc20Success(response){
		document.all.akb020.value = response.data.aaz294;
		document.all.aaz107.value = response.data.aaz294;
		odin.setSelectValue("sakb020", response.data.akc172);
	}

	function changeAaz267(){
		getEgressHospitalize(document.all.aaz267.value);
	}

