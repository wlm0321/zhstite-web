	var nNum=0;
	var nCheck=true;
	var nAac001;
	var nEac001;
	var nAac003;
	var nAae135;
	var nAab301;
	var nEab009;
	var nEab030;
	var selectedRow=null;
	var canSave = false;
	var cNum=0;
	var deleteData = new Array();
	function query(){
	
	}
	
	function compute(){
		
	}
	var aac001;
	function clear(){
		odin.reset();
	}
	//////////////////////人员信息查询//////////////////////////////
	function  getPersonnelInfo(response){
		
		aac001=response.aac001;
		
		nAac001=response.aac001;
		nAac003=response.aac003;
		nEac001=response.eac001;
		nAae135=response.aae135;
		getPersonnelInfos(aac001,getPersonnelInfosSucc,null);

		
	}
	
	function getPersonnelInfosSucc(response){
		var hkm1Store=Ext.getCmp("hkm1").store;
  		var hkm1Data=new Array(response.data.length);
  		if(response.data.length>0)
  		{
	  		for(var i=0;i<response.data.length;i++){
	  			hkm1Data[i] = new Ext.data.Record({});//response.data[i]
	 			hkm1Data[i].data.num=i+1;//hkm1Store.data.itemAt(i).get('num');//序号
	  			hkm1Data[i].data.check=response.data[i].check;
	  			hkm1Data[i].data.aaz308=response.data[i].aaz308;
	  			hkm1Data[i].data.eac001=response.data[i].eac001;
	  			nEac001=response.data[i].eac001;
	  			hkm1Data[i].data.aac001=response.data[i].aac001;
	  			nAac001=response.data[i].aac001;
	  			
	  			hkm1Data[i].data.aab301=response.data[i].aab301;
	  			hkm1Data[i].data.eab009=response.data[i].eab009;
	  			hkm1Data[i].data.eab030=response.data[i].eab030;
	  			nAab301=response.data[i].aab301;
				nEab009=response.data[i].eab009;
				nEab030=response.data[i].eab030;
	  			hkm1Data[i].data.aac003=response.data[i].aac003;
	  			nAac003=response.data[i].aac003;
	  			hkm1Data[i].data.aae135=response.data[i].aae135;
	  			nAae135=response.data[i].aae135;
	  			hkm1Data[i].data.aae140=response.data[i].aae140;
	  			hkm1Data[i].data.eae020=response.data[i].eae020;
	  			hkm1Data[i].data.hkc326=response.data[i].hkc326;
	  			hkm1Data[i].data.hkc327=response.data[i].hkc327;
	  			if(response.data[i].aae030==''||response.data[i].aae030==null){
	  				hkm1Data[i].data.aae030=response.data[i].aae030;
	  			}else{
	  				hkm1Data[i].data.aae030=response.data[i].aae030.substr(0,4)+"-"+response.data[i].aae030.substr(4,2)+"-"+response.data[i].aae030.substr(6,2);
	  			}
	  			if(response.data[i].aae031==''||response.data[i].aae031==null){
	  				hkm1Data[i].data.aae031=response.data[i].aae031;
	  			}else{
	  				hkm1Data[i].data.aae031=response.data[i].aae031.substr(0,4)+"-"+response.data[i].aae031.substr(4,2)+"-"+response.data[i].aae031.substr(6,2);
	  			}
	  			hkm1Data[i].data.hkc329=response.data[i].hkc329;
	  			hkm1Data[i].data.eka014=response.data[i].eka014;
	  			hkm1Data[i].data.hkc328=response.data[i].hkc328;
	  			hkm1Data[i].data.aae011=response.data[i].aae011;
	  			hkm1Data[i].data.aae036=response.data[i].aae036;
	  			hkm1Data[i].data.aae014=response.data[i].aae014;
	  			hkm1Data[i].data.aae015=response.data[i].aae015;
	  			hkm1Data[i].data.error=response.data[i].error;
	  			nNum=i+1;
	  		}  		
	  		hkm1Store.removeAll();
	  		hkm1Store.add(hkm1Data); 	
	  		document.all.aac001.value=nAac001;
	  		document.all.aac003.value=nAac003;
			document.all.aae135.value=nAae135;
			document.all.eac001.value=nEac001;
  		}
  		else{
  			odin.confirm
	    	('该人员无医疗救助信息，是否添加？',
	    		function(btn)
		    	{
		    		if(btn=="ok")
		    		{
		    			
		    			getBasicMess(aac001,getMessSucc,null)
		    		}
		    		else
		    		{
		    			odin.reset();
		    		}
		    	},
		    	'提示'
	    	);
  		}
	}
	
	function doReady(e){
		var row = e.row;
		var column = e.column;
		if(column == 1){
			e.cancel = true; 
		}else{
			if(selectedRow != row){
				selectedRow = row;
			}
		} 
    }
    
    function doEdit(e){
    	change(e);
    	var grid = e.grid;
    	var row = e.row;
		var column = e.column;
		var rowData = grid.store.getAt(row);
		
		var benefitListStore=Ext.getCmp("hkm1").store;
	
    	var hkc326 = benefitListStore.data.itemAt(row).get('hkc326');
    	document.all.hkc326now.value=hkc326;
		if(hkc326=="4"){
			benefitListStore.data.itemAt(row).set("eka014","13");
		}else{
			benefitListStore.data.itemAt(row).set("eka014","09");
		} 

		var hkc327 = benefitListStore.data.itemAt(row).get('hkc327');
		canSave = true; 
    }
    
    function change(e){
	    var grid = e.grid;
	    var field = e.field;
	    var value = e.value;
	    var row = e.row;
	  	var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
	    if(eval("window."+field+"_select")){
	        sel_data  = eval(field+"_select");
	        for(i=0;i<sel_data.length;i++){
	            if(sel_data[i][1] == value){
	                grid.store.getAt(row).set(field,sel_data[i][0]);
	            }
	        }
	    }
	    var rowData = grid.store.getAt(row);
	}
	
	function doAdd(){
		if(aac001==null){
			alert("请先使用人员搜索框选择人员!");
			return;
		}
		odin.addGridRowData('hkm1',{check:nCheck,num:''+nNum,aaz308:'0',eac001:''+nEac001,aac001:''+nAac001,aab301:''+nAab301,
			eab009:''+nEab009,eab030:''+nEab030,aac003:''+nAac003,aae135:''+nAae135,aae140:'',eae020:'',hkc326:'',hkc327:'',aae030:'2015-01-01',
			aae031:'',hkc329:'',eka014:'',hkc328:'',aae011:'',aae036:'',aae014:'',aae015:'',error:''});
			canSave = true;
	
	}
	function getMessSucc(response)
	{
		if(response!=null&&response.data.length>0)	
		{
			document.all.aac001.value=response.data[0].aac001;
			document.all.aac003.value=response.data[0].aac003;
			document.all.aae135.value=response.data[0].aae135;
			document.all.eac001.value=response.data[0].eac001;
			nAab301=response.data[0].aab301;
			nEab009=response.data[0].eab009;
			nEab030=response.data[0].eab030;
			nNum=nNum+1;
			var hkm1Store=Ext.getCmp("hkm1").store;
			hkm1Store.removeAll();
			odin.addGridRowData('hkm1',{check:nCheck,num:''+nNum,aaz308:'0',eac001:''+nEac001,aac001:''+nAac001,aab301:''+response.data[0].aab301,
			eab009:''+response.data[0].eab009,eab030:''+response.data[0].eab030,aac003:''+nAac003,aae135:''+nAae135,aae140:'',eae020:'',hkc326:'',hkc327:'',aae030:'2015-01-01',
			aae031:'',hkc329:'',eka014:'',hkc328:'',aae011:'',aae036:'',aae014:'',aae015:'',error:''});
			canSave = true;
		}
	}
	function doDel(){
		if(selectedRow == null){
			alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("hkm1").store;
		var listData=new Array();
		
		var aaz308=benefitListStore.data.itemAt(selectedRow).get('aaz308');
//		alert(aaz308);
		if(aaz308!="0"){
			alert("原始数据不允许删除!\n需作废该记录请填写结束时间!");
			return;
		}else{
			if(!confirm("是否删除数据!"+"\n"+"继续操作点 “确定”")){
	      		return;
	    	}
		}
	
		deleteData[cNum] = benefitListStore.getAt(selectedRow).data; 
		cNum++;
	
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectedRow){
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.num=j+1;
		  		listData[j].data.check=benefitListStore.data.itemAt(i).get('check');
	  			listData[j].data.aaz308=benefitListStore.data.itemAt(i).get('aaz308');
	  			listData[j].data.eac001=benefitListStore.data.itemAt(i).get('eac001');
	  			listData[j].data.aac001=benefitListStore.data.itemAt(i).get('aac001');
	  			
	  			listData[j].data.aab301=benefitListStore.data.itemAt(i).get('aab301');
	  			listData[j].data.eab009=benefitListStore.data.itemAt(i).get('eab009');
	  			listData[j].data.eab030=benefitListStore.data.itemAt(i).get('eab030');
	  			
	  			listData[j].data.aac003=benefitListStore.data.itemAt(i).get('aac003');
	  			listData[j].data.aae135=benefitListStore.data.itemAt(i).get('aae135');
	  			listData[j].data.aae140=benefitListStore.data.itemAt(i).get('aae140');
	  			listData[j].data.eae020=benefitListStore.data.itemAt(i).get('eae020');
	  			listData[j].data.hkc326=benefitListStore.data.itemAt(i).get('hkc326');
	  			listData[j].data.hkc327=benefitListStore.data.itemAt(i).get('hkc327');
	  			listData[j].data.aae030=benefitListStore.data.itemAt(i).get('aae030');
	  			listData[j].data.aae031=benefitListStore.data.itemAt(i).get('aae031');
	  			listData[j].data.hkc329=benefitListStore.data.itemAt(i).get('hkc329');
	  			listData[j].data.eka014=benefitListStore.data.itemAt(i).get('eka014');
	  			listData[j].data.hkc328=benefitListStore.data.itemAt(i).get('hkc328');
	  			listData[j].data.aae011=benefitListStore.data.itemAt(i).get('aae011');
	  			listData[j].data.aae036=benefitListStore.data.itemAt(i).get('aae036');
	  			listData[j].data.aae014=benefitListStore.data.itemAt(i).get('aae014');
	  			listData[j].data.aae015=benefitListStore.data.itemAt(i).get('aae015');
	  			listData[j].data.error=benefitListStore.data.itemAt(i).get('error');
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 		
		
		canSave = true;
		selectedRow = null;
	}
	
	function checkBoxColClick(rowIndex,colIndex,dataIndex,gridName){
		var listStore=Ext.getCmp(gridName).store;		
		var aaz308=listStore.data.itemAt(rowIndex).get('aaz308');
		var check=listStore.data.itemAt(rowIndex).get('check');
		if(aaz308!="0"){
			alert("原始数据,必须勾选!");
			return;
		}else{
			if(check==true){
	      		listStore.data.itemAt(rowIndex).set('check',false);
	    	}else{
	    		listStore.data.itemAt(rowIndex).set('check',true);
	    	}
		}
	}
	
	function checkBoxSelectAllClick(gridName,dataIndex){
		var listStore=Ext.getCmp(gridName).store;
		for(var i=0;i<listStore.data.length;i++){ 
			var aaz308=listStore.data.itemAt(i).get('aaz308');
			var check=listStore.data.itemAt(i).get('check');
			if(aaz308!="0"){
				listStore.data.itemAt(i).set('check',true);
			}
		}
	}
	
	function save(){
		if(!canSave){
    		alert("没有进行过操作！不用保存！");
    		return;
    	}

    	odin.getGridJsonData("hkm1");
     	odin.submit(document.civilthreenoorholdermodifyForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();

	}
	
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color:rgb(180,200,220);'>请编辑</div>";
		}else{
			return value;
		}
	}

