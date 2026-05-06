
	var nCheck=true;
	var nAac001;
	var nEac001;
	var nAac003;
	var nAac004;
	var nAae135;
	var selectedRow=null;
	var canSave = false;
	
	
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
		var kc70Store=Ext.getCmp("kc70").store;
  		var kc70Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			kc70Data[i] = new Ext.data.Record({});//response.data[i]
// 			kc70Data[i].data.num=i+1;//hkm1Store.data.itemAt(i).get('num');//序号
			kc70Data[i].data.aaa="原始";
 			kc70Data[i].data.aaaaaa="0";//0:原始 1:新增 2:修改
//  			kc70Data[i].data.check=response.data[i].check;
  			kc70Data[i].data.ekz070=response.data[i].ekz070;
  			kc70Data[i].data.eac001=response.data[i].eac001;
  			nEac001=response.data[i].eac001;
  			kc70Data[i].data.aac001=response.data[i].aac001;
  			nAac001=response.data[i].aac001;
  			kc70Data[i].data.aac003=response.data[i].aac003;
  			nAac003=response.data[i].aac003;
  			kc70Data[i].data.aae135=response.data[i].aae135;
  			nAae135=response.data[i].aae135;
  			kc70Data[i].data.eae020=response.data[i].eae020;
  			kc70Data[i].data.aac004=response.data[i].aac004;
  			nAac004=response.data[i].aac004;
  			kc70Data[i].data.aae013=response.data[i].aae013;
  			if(response.data[i].aae030==''||response.data[i].aae030==null){
  				kc70Data[i].data.aae030=response.data[i].aae030;
  			}else{
  				kc70Data[i].data.aae030=response.data[i].aae030.substr(0,4)+"-"+response.data[i].aae030.substr(4,2)+"-"+response.data[i].aae030.substr(6,2);
  			}
  			if(response.data[i].aae031==''||response.data[i].aae031==null){
  				kc70Data[i].data.aae031=response.data[i].aae031;
  			}else{
  				kc70Data[i].data.aae031=response.data[i].aae031.substr(0,4)+"-"+response.data[i].aae031.substr(4,2)+"-"+response.data[i].aae031.substr(6,2);
  			}
  			kc70Data[i].data.aae100=response.data[i].aae100;
  			kc70Data[i].data.aae011=response.data[i].aae011;
  			kc70Data[i].data.aae036=response.data[i].aae036;
  			kc70Data[i].data.eky011=response.data[i].eky011;
  			kc70Data[i].data.eky012=response.data[i].eky012;
  			kc70Data[i].data.eky013=response.data[i].eky013;
  			nNum=i+1;
  		}  		
  		kc70Store.removeAll();
  		kc70Store.add(kc70Data);
  		document.all.aac001.value=nAac001;
  		document.all.aac003.value=nAac003;
		document.all.aae135.value=nAae135;
		document.all.eac001.value=nEac001;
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
		var data=Ext.getCmp("kc70").store.data;
		if(data.itemAt(row).get('aaaaaa')=='0'){
			data.itemAt(row).set('aaaaaa','2') ;
		}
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
	
	function checkBoxSelectAllClick(gridName,dataIndex){
		var listStore=Ext.getCmp(gridName).store;
		for(var i=0;i<listStore.data.length;i++){ 
			var ekz070=listStore.data.itemAt(i).get('ekz070');
			var check=listStore.data.itemAt(i).get('check');
			if(ekz070!="0"){
				listStore.data.itemAt(i).set('check',false);
			}
		}
	}

	function checkBoxColClick(rowIndex,colIndex,dataIndex,gridName){
		var listStore=Ext.getCmp(gridName).store;
		var ekz070=listStore.data.itemAt(rowIndex).get('ekz070');
		var check=listStore.data.itemAt(rowIndex).get('check');
		if(ekz070!="0"){
			alert("原始数据,请选择有效标志做失效处理!");
			return;
		}else{
			if(check==true){
	      		listStore.data.itemAt(rowIndex).set('check',false);
	    	}else{
	    		listStore.data.itemAt(rowIndex).set('check',true);
	    	}
		}
	}

	function save(){
		if(!canSave){
    		alert("没有进行过操作！不用保存！");
    		return;
    	}
    	var listStore=Ext.getCmp("kc70").store;
     	if(listStore.data.length==0){
  			alert("请增加登记记录后点击保存");
  			return false;
  		}
    	odin.getGridJsonData("kc70");
     	odin.submit(document.DiffMedPersonnalRegForm,saveSuccess,null);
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
	
	//增加信息
	function openAddQuery(){
	  	var aac001=document.all.aac001.value;
	  	var aae030n=document.all.aae030n.value;
	  	if(aac001==null||aac001==""){
	  		alert("请先录入人员！");
	  		return;
	  	}
		odin.addGridRowData('kc70',{aaa:'<a href=javascript:DeleteA();>删除</a>',
		aaaaaa:'1',ekz070:"0",eac001:nEac001,aac001:nAac001,
		aac003:nAac003,aac004:nAac004,aae135:nAae135,eae020:'20',aae030:aae030n,aae031:null,
		aae100:'1',eky011:'0',eky012:'0',eky013:'0',aae011:null,aae036:null,aae013:null});
	}
	
	//删除信息
	function DeleteA(){
		var grid=Ext.getCmp("kc70");
		var cell=grid.getSelectionModel().getSelectedCell();
		var record=grid.store.getAt(cell[0]);
		grid.store.remove(record);
	}
	
	//删除信息
//	function openDelQuery(){
//	  	var aac001=document.all.aac001.value;
//	  	if(aac001==null||aac001==""){
//	  		alert("请先录入人员！");
//	  		return;
//	  	}
	  	
//	  	var grid=Ext.getCmp("kc70").store;
//	  	var row = grid.getSelectionModel().getSelections();
//	  	alert(row);
//	  	var listCount=0;
//	  	var listStore=Ext.getCmp("kc70").store;
//		for(var i=0;i<listStore.data.length;i++){ 
//			var check=listStore.data.itemAt(i).get('check');
//			if(check==false){
//				listCount=listCount+1;
//			}
//		}
//		alert(listCount);
//		if(listCount>0){
//			var kc70Store=Ext.getCmp("kc70").store;
//  			var kc70Data=new Array(listCount);
//  			for(var i=0;i<listStore.data.length;i++){
//	  			var check=listStore.data.itemAt(i).get('check');
//				if(check==false){
//		  			kc70Data[i] = new Ext.data.Record({});
//		 			kc70Data[i].data.aaaaaa=listStore.data.itemAt(i).get('aaaaaa');//0:原始 1:新增 2:删除
//		  			kc70Data[i].data.check=listStore.data.itemAt(i).get('check');;
//		  			kc70Data[i].data.ekz070=listStore.data.itemAt(i).get('ekz070');
//		  			kc70Data[i].data.eac001=listStore.data.itemAt(i).get('eac001');
//		  			kc70Data[i].data.aac001=listStore.data.itemAt(i).get('aac001');
//		  			kc70Data[i].data.aac003=listStore.data.itemAt(i).get('aac003');
//		  			kc70Data[i].data.aae135=listStore.data.itemAt(i).get('aae135');
//		  			kc70Data[i].data.eae020=listStore.data.itemAt(i).get('eae020');
//		  			kc70Data[i].data.aac004=listStore.data.itemAt(i).get('aac004');
//		  			kc70Data[i].data.aae013=listStore.data.itemAt(i).get('aae013');
//		  			kc70Data[i].data.aae030=listStore.data.itemAt(i).get('aae030');
//		  			kc70Data[i].data.aae031=listStore.data.itemAt(i).get('aae031');
//		  			kc70Data[i].data.aae100=listStore.data.itemAt(i).get('aae100');
//		  			kc70Data[i].data.aae011=listStore.data.itemAt(i).get('aae011');
//		  			kc70Data[i].data.aae036=listStore.data.itemAt(i).get('aae036');
//		  			kc70Data[i].data.eky011=listStore.data.itemAt(i).get('eky011');
//		  			kc70Data[i].data.eky012=listStore.data.itemAt(i).get('eky012');
//		  			kc70Data[i].data.eky013=listStore.data.itemAt(i).get('eky013');
//				}
//	  		}  		
//	  		kc70Store.removeAll();
//	  		kc70Store.add(kc70Data);
//		}
	  	
//	  	var grid=Ext.getCmp("kc70");
//	  	var sm = grid.getSelectionModel(); 
//		var record = sm.getSelections(); 
//		grid.getStore().remove(record); 
	  	
//	  	var grid=Ext.getCmp("kc70");
//	  	var listStore=grid.store;
//		for(var i=0;i<listStore.data.length;i++){ 
//		  	var check=listStore.data.itemAt(i).get('check');
//		  	if(check==true){
//				var record=listStore.getAt(cell[i]);
//				grid.store.remove(record);
//		  	}
//		}
//	}

