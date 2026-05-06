	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}
	}
	
	function doAae031(obj){
		doTime(obj);
		var today = new Date();
		var a = today.format('Y-m-d');
		if(obj.value>a){
			alert("不能大于今天!");
			obj.value=a;
		}
	}
	
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	function checkRetrieAdminAudit(response){
		var aac001=response.aac001;
		var aac003=response.aac003;
		document.all.aac001.value=aac001;
		document.all.aac003.value=aac003;
		isEspPacient(aac001,checkSuccess,failed);
		}
	function checkSuccess(response){
		odin.ext.getCmp('grid2').store.removeAll();
		document.all.ake010_str.value=response.data.startDate;
		document.all.ake010_end.value=response.data.endDate;
		document.all.akc021.value=response.data.dylb;
		document.all.ybnd.value=response.data.ybnd;
		}
	function qingKong(){
		odin.reset();
	}
	function failed(){
		alert("该人员不是特殊人员!");
		odin.reset();
	}
	function getInfo(){
		odin.ext.getCmp('grid2').store.removeAll();
		if(document.all.aac001.value==""){
			alert("请选择人员!");
			return false;
		}
		var pqDTO={};
		pqDTO.aac001=document.all.aac001.value;
		pqDTO.start=document.all.ake010_str.value;
		pqDTO.end=document.all.ake010_end.value;
		queryItemInfo(pqDTO,success,doFail);
		}
	function success(response){
		var gridStore=Ext.getCmp("grid2").store;
	  	var gridData=new Array(response.data.kc24List.length); 
		for(var i=0;i<response.data.kc24List.length;i++){		
			gridData[i]=new Ext.data.Record({});
	  		gridData[i].data.check=false;
	  		gridData[i].data.aaz308=(response.data.kc24List[i])[1].aaz308;
	  		gridData[i].data.aaz216=(response.data.kc24List[i])[0].aaz216;
	  		gridData[i].data.aaz217=(response.data.kc24List[i])[0].aaz217;
	  		gridData[i].data.aae044=(response.data.kc24List[i])[2].aae044;
	  		gridData[i].data.akc190=(response.data.kc24List[i])[0].akc190;
	  		gridData[i].data.ake010=(response.data.kc24List[i])[0].ake010;
	  		gridData[i].data.akb081=(response.data.kc24List[i])[0].akb081;
	  		gridData[i].data.akc264=0;
	  		gridData[i].data.ake034=(response.data.kc24List[i])[0].ake034;
	  		gridData[i].data.akb067=(response.data.kc24List[i])[0].akb067;
	  		gridData[i].data.ake043=(response.data.kc24List[i])[0].ake043;
	  		gridData[i].data.kbje=(response.data.kc24List[i])[0].akb081-(response.data.kc24List[i])[0].eke045-(response.data.kc24List[i])[0].ake034-(response.data.kc24List[i])[0].ake043;
			gridData[i].data.DYZXJSDH=(response.data.kc24List[i])[1].ekz006;
		}
		gridStore.removeAll();
		gridStore.add(gridData);
		}
	function doFail(){
	}
	function checkChange(value, params, record,rowIndex,colIndex,ds){
		var rtn = '';rtn += '<div class="x-grid-editor">';
   	   rtn += '<div class="x-form-check-wrap">';
   	   if(value==true)
   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'" +
   	   		" checked />";}
   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")' " +
   	   		"/>";rtn += '</div></div>';}
   	   		odin.checkboxds = ds;return rtn;
	}
	var rowID;
	function doRowDbClick(a,r,rowIndex){
	    var grid = odin.ext.getCmp('grid2');
		var aaz216 = grid.store.getAt(rowIndex).get('aaz216');
		var aaz217 = grid.store.getAt(rowIndex).get('aaz217');
		rowID=rowIndex;
		updateExpense(aaz216,aaz217,updateSuccess,null,true,true);
	}
	function updateSuccess(response){
		var kc24ListStore=Ext.getCmp("grid2").store.data;
		kc24ListStore.itemAt(rowID).set('akc264',odin.round(response.data,2));
		kc24ListStore.itemAt(rowID).set('kbje',odin.round((kc24ListStore.itemAt(rowID).get('akb081')-kc24ListStore.itemAt(rowID).get('akc264')-kc24ListStore.itemAt(rowID).get('ake034')-kc24ListStore.itemAt(rowID).get('ake043')),2));
	}
	function saveInfo(){	
		var gridStore=Ext.getCmp("grid2").store;
		var isCheck = false;
		  	for(i=0;i<gridStore.getCount();i++){
		  	    var rs = gridStore.getAt(i);
		  	    if(rs.get('check')==true){
		  	       isCheck = true;
		  	    }
		  	}
		  	if(isCheck==false){
		  	   alert("请选择数据");
		  	   return false
		  	}
		var kbze=0;
	 	for(i=0;i<gridStore.getCount();i++){
	    	var rs = gridStore.getAt(i);
	    	if(rs.get('check')==true){
		  	    kbze=kbze+rs.get('kbje');
		  	    }
	  	   }
	  	document.all.ekd007.value=kbze;
		odin.getGridJsonData("grid2"); 
		odin.submit(document.payForm,saveSuccess,null);
		}
		function saveSuccess(response){
			alert("保存成功!");
			odin.billPrint("YW03010019","","JZID "+response.data,true);
			getInfo();
	}
	function save(){
		saveInfo();
	}
	
	function queryQualification1(obj){
		doAae031(obj);
		var mrriDTO = {};
		mrriDTO.cnb="c";
		mrriDTO.aac001=document.all.aac001.value;
  		mrriDTO.aae031=document.all.ake010_end.value;
  	
  		queryQualification(mrriDTO,queryQualificationSuccess,null); 		
  	}
  	function queryQualificationSuccess(response){
  		if(response.data.cnbbj==-1){
  			alert("该人员没有参加基本医疗，不能报销");
  			return;
  		}
  		if(response.data.txbz == 1){
  			alert("特殊人员该年度已提现，不能报销");
  			return;
  		}
  	}

