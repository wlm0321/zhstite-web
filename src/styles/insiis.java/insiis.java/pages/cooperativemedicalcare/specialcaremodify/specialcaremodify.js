
	var nCheck=true;
	var nAac001;
	var nEac001;
	var nAac003;
	var nAae135;
	var nAab301;
	var selectedRow=null;
	var canSave = false;
	
	var nNum=0
	var aac001;
	var eac001;
	var aaz001;
	function query(){}
	 
	function compute(){}
	
	function clear(){
		odin.reset();
	}
	
		//////////////////////人员信息查询//////////////////////////////
	function  getPersonnelInfo(response){
		
		aac001=response.aac001;
		getPersonnelInfos(aac001,getPersonnelInfosSucc,null);		
	}
	
	function getPersonnelInfosSucc(response){
		
		var acn5Store=Ext.getCmp("acn5").store;
  		var acn5Data=new Array(response.data.length);
  		if(response.data.length>0)
  		{
	  		for(var i=0;i<response.data.length;i++){
	  			acn5Data[i] = new Ext.data.Record({});//response.data[i]
	 			acn5Data[i].data.num=i+1;//hkm1Store.data.itemAt(i).get('num');//序号
	  			acn5Data[i].data.check=response.data[i].check;
	  			acn5Data[i].data.aaz308=response.data[i].aaz308;
	  			acn5Data[i].data.aaz001=response.data[i].aaz001;
	  			acn5Data[i].data.eac001=response.data[i].eac001;
	  			nEac001=response.data[i].eac001;
	  			acn5Data[i].data.aac001=response.data[i].aac001;
	  			nAac001=response.data[i].aac001;
	  			acn5Data[i].data.aac003=response.data[i].aac003;
	  			nAac003=response.data[i].aac003;
	  			acn5Data[i].data.aae135=response.data[i].aae135;
	  			nAae135=response.data[i].aae135;
	  			acn5Data[i].data.aae140=response.data[i].aae140;
	  			acn5Data[i].data.eae020=response.data[i].eae020;
	  			acn5Data[i].data.aab301=response.data[i].aab301;
	  			aab301=response.data[i].aab301;
	  			acn5Data[i].data.eab009=response.data[i].eab009;
	  			acn5Data[i].data.eab030=response.data[i].eab030;
	  			acn5Data[i].data.aac004=response.data[i].aac004;
	  			acn5Data[i].data.aae006=response.data[i].aae006;
	  			acn5Data[i].data.eac139=response.data[i].eac139;
	  			acn5Data[i].data.eac140=response.data[i].eac140;
	  			acn5Data[i].data.eac141=response.data[i].eac141;
	  			acn5Data[i].data.eac142=response.data[i].eac142;
	  			acn5Data[i].data.eac143=response.data[i].eac143;
	  			acn5Data[i].data.eac144=response.data[i].eac144;
	  			acn5Data[i].data.eac146=response.data[i].eac146;
	  			acn5Data[i].data.aae013=response.data[i].aae013;
	  			if(response.data[i].aae030==''||response.data[i].aae030==null){
	  				acn5Data[i].data.aae030=response.data[i].aae030;
	  			}else{
	  				acn5Data[i].data.aae030=response.data[i].aae030.substr(0,4)+"-"+response.data[i].aae030.substr(4,2)+"-"+response.data[i].aae030.substr(6,2);
	  			}
	  			if(response.data[i].aae031==''||response.data[i].aae031==null){
	  				acn5Data[i].data.aae031=response.data[i].aae031;
	  			}else{
	  				acn5Data[i].data.aae031=response.data[i].aae031.substr(0,4)+"-"+response.data[i].aae031.substr(4,2)+"-"+response.data[i].aae031.substr(6,2);
	  			}
	  			acn5Data[i].data.eka014=response.data[i].eka014;
	  			acn5Data[i].data.aae011=response.data[i].aae011;
	  			acn5Data[i].data.aae036=response.data[i].aae036;
	  			acn5Data[i].data.aae014=response.data[i].aae014;
	  			acn5Data[i].data.aae015=response.data[i].aae015;
	  			acn5Data[i].data.error=response.data[i].error;
	  			nNum=i+1;
	  		}  		
	  		acn5Store.removeAll();
	  		acn5Store.add(acn5Data);
	  		document.all.aac001.value=nAac001;
	  		document.all.aac003.value=nAac003;
			document.all.aae135.value=nAae135;
			document.all.eac001.value=nEac001;
  		}
  		else
  		{
  			
  			odin.confirm
	    	('该人员无优抚信息，是否添加？',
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
	function getMessSucc(response)
	{
		if(response!=null&&response.data.length>0)	
		{
			document.all.aac001.value=response.data[0].aac001;
			document.all.aac003.value=response.data[0].aac003;
			document.all.aae135.value=response.data[0].aae135;
			document.all.eac001.value=response.data[0].eac001;
			nEac001=response.data[0].eac001;
			nAac001=response.data[0].aac001;
			nAac003=response.data[0].aac003;
			nAae135=response.data[0].aae135;
			nAab301=response.data[0].aab301;
			nNum=nNum+1;
			var acn5Store=Ext.getCmp("acn5").store;
			acn5Store.removeAll();
			odin.addGridRowData('acn5',{check:nCheck,num:''+nNum,aaz308:'0',eac001:''+response.data[0].eac001,aac001:''+aac001,aab301:''+response.data[0].aab301,
			eab009:''+response.data[0].eab009,eab030:''+response.data[0].eab030,aac003:''+response.data[0].aac003,aae135:''+response.data[0].aae135,aae140:'',eae020:'',hkc326:'',hkc327:'',aae030:''+SysParam.sysdate,
			aae031:'',hkc329:'',eka014:'',hkc328:'',aae011:'',aae036:'',aae014:'',aae015:'',error:''});
			canSave = true;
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
    	odin.getGridJsonData("acn5");
     	odin.submit(document.specialcaremodifyForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
		alert("保存成功！");
	 	odin.reset();
	}
	
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color:rgb(180,200,220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>"; 
			return value;
		}
	}
	function doAdd()
	{

		if(aac001==null){
			alert("请先使用人员搜索框选择人员!");
			return;
		}
		nNum=nNum+1;
		
		odin.addGridRowData('acn5',{check:nCheck,num:''+nNum,aaz308:'0',eac001:''+nEac001,aac001:''+nAac001,aab301:nAab301,
		eab009:'',eab030:'',aac003:''+nAac003,aae135:''+nAae135,aae140:'',eae020:'',hkc326:'',hkc327:'',aae030:'',
		aae031:'',hkc329:'',eka014:'',hkc328:'',aae011:'',aae036:'',aae014:'',aae015:'',error:''});
		canSave = true;
		
	}
	
	

