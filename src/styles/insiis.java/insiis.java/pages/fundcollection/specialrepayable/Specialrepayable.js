	var aac001;
	var aaz001;
var array_med=new Array(6);
var array_old=new Array(10);
var aaz159_m=null;
var aaz159_o=null;
	function findPersonInfo(response){
    	aac001 = response.aac001;
    	document.all.aac001.value = aac001;
    	document.all.aac001_p.value = response.aac001;
    	
    	var eac001=response.eac001;
		 var aac003=response.aac003;
		 var aae135=response.aae135;
		   document.all.eac001.value = eac001;
		    document.all.aac003.value = aac003;
		     document.all.aae135.value = aae135;
		     
		     getEaz137(aac001,getEaz137Succ,null);
	}
	function getEaz137Succ(response){
		document.all.eaz137.value=response.data.eaz137;
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		aaz001=rs.data.aaz001;
		//document.all.aaz001.value = aaz001;
	}
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
			odin.setSelectValue('eaz133','2');
		}
	}
	
	function doAdd(){
		//odin.doClearFilter(Ext.getCmp('grid1'));
		odin.addGridRowData('grid1',{aae140:'',ezd001:'',eac003:'',aae003:'',aic020:'0',aae020:'0',aae021:'0',aae022:'0',aae023:'0',aae024:'0',aae025:'0',aae026:'0',aae027:'0',aae028:'0',aae029:'0',aae058:''});
	}
	
//	function doFilterCheck(record,id){
//		var check = record.get('check');
//    	return check;
//	}

	function openInsertWindow(){
    	document.all.aaz001_p.value=aaz001;
		//odin.showWindowWithSrc('query',contextPath+"/pages/fundcollection/specialrepayable/OpenQueryWindow.jsp");
		window.odin.showWindowWithSrc('insert',contextPath+"/pages/fundcollection/specialrepayable/OpenInsertWindow.jsp");
	}
	
	function insertInsureCollectInfo(aac001,aae140,aic020,aaz289,
		aab033,aae041,aae042,eac002,aae078,aaa115){
		var aac001s=document.all.aac001.value;
		getPersonFundCollectInfoByManualInsert(aac001s,aae140,aic020,aaz289,
		aab033,aae041,aae042,eac002,aae078,aaa115,getPersonFundCollectInfoByManualInsertSucc,null,true,true);
	} 
	
	function getPersonFundCollectInfoByManualInsertSucc(response){
  		var collectStore=Ext.getCmp("grid1").store;
  		/*
  		var collectData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.check=true;
            collectData[i].data.flag="insert";
            collectData[i].data.year=response.data[i].year;
            collectData[i].data.aaz157=response.data[i].aaz157;
            collectData[i].data.aae140=response.data[i].aae140;	
            collectData[i].data.ezd001=response.data[i].ezd001;	
            collectData[i].data.aae002=response.data[i].aae002;
            collectData[i].data.aae003=response.data[i].aae003;
            collectData[i].data.aic020=response.data[i].aic020;
            collectData[i].data.eac003=response.data[i].eac003;	
            collectData[i].data.aae058=response.data[i].aae058;	  
            collectData[i].data.aae020=response.data[i].aae020;	
            collectData[i].data.aae022=response.data[i].aae022;
            collectData[i].data.aae021=response.data[i].aae021;	 	
            collectData[i].data.aae023=response.data[i].aae023;	        
            collectData[i].data.aae024=response.data[i].aae024;	
            collectData[i].data.aae025=response.data[i].aae025;	
            collectData[i].data.aae026=response.data[i].aae026;	
            collectData[i].data.aae027=response.data[i].aae027;	
            collectData[i].data.aae028=response.data[i].aae028;	
            collectData[i].data.aae029=response.data[i].aae029;	 
            collectData[i].data.aab004=response.data[i].aab004;
            collectData[i].data.aae078=response.data[i].aae078;	
            collectData[i].data.aaa115=response.data[i].aaa115;
            var aae079=odin.Ajax.formatDateTime(response.data[i].aae079);
            aae079=aae079.replace(/-/, "/");
            //alert(aae079);
            var time=new Date(aae079);
            //alert(time);
            collectData[i].data.aae079=time;
            collectData[i].data.aae079=response.data[i].aae079;
            collectData[i].data.aaz223=response.data[i].aaz223;
            collectData[i].data.eac002=response.data[i].eac002;
            collectData[i].data.aab033=response.data[i].aab033;
            collectData[i].data.aaz289=response.data[i].aaz289;
  		} 
  		* */
  		collectStore.removeAll();
  		//collectStore.add(collectData);   
  		collectStore.add(response);    
  		
   	    var oldstr='';
   	    for(var i=0;i<array_old.length;i++){
   	    		oldstr+=array_old[i];
   	    }
   	    document.all.oldstr.value=oldstr;
   	    document.all.aaz159_old.value=aaz159_o;
   	    
   	    var medstr='';
   	    for(var j=0;j<array_med.length;j++)
   	    		medstr+=array_med[j];
   	    document.all.medstr.value=medstr;
   	    document.all.aaz159_med.value=aaz159_m;
   }
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('grid1'));
	}
	function doRemoveAll(){
	 odin.doFilterGridCueData(Ext.getCmp('grid1'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function afterChange(e){
		var grid = e.grid;
     	var value = e.value;
     	var row = e.row;
     	var column = e.column;
     	var rowData = grid.store.getAt(row);
     	for(var i=0;i<row+1;i++){
     		var aae020 = rowData.get("aae020");
     		var aae022 = rowData.get("aae022");
     		var aae026 = rowData.get("aae026");
     		var aae028 = rowData.get("aae028");
     		if(aae020==0){
     			aae020 = "";
     		}
     		if(aae022==0){
     			aae022 = "";
     		}
     		if(aae026==0){
     			aae026 = "";
     		}
     		if(aae028==0){
     			aae028 = "";
     		}
     		var sum = aae020 + aae022 + aae026 + aae028;
     		rowData.set("aae058",sum);
     	}
     //	 var aae140 = rowData.get("aae140");
		    if (odin.cueSelectArrayData.length > 0) {
				eval("window.aae140"   + "_select = odin.cueSelectArrayData; ");
		    }
	        if(eval("window."+'aae140'+"_select")){
	            sel_data  = eval('aae140'+"_select");
	            for(i=0;i<sel_data.length;i++){
	                if(sel_data[i][1] == value){
	                    grid.store.getAt(row).set('aae140',sel_data[i][0]);
	                }
	       		 }
        	}
        	
        	if (odin.cueSelectArrayData.length > 0) {
				eval("window.ezd001"   + "_select = odin.cueSelectArrayData; ");
		    }
	        if(eval("window."+'ezd001'+"_select")){
	            sel_data  = eval('ezd001'+"_select");
	            for(i=0;i<sel_data.length;i++){
	                if(sel_data[i][1] == value){
	                    grid.store.getAt(row).set('ezd001',sel_data[i][0]);
	                }
	       		 }
        	}
     	
	}
	function doRemove(){
		
	}
	
	function query(){
	}
	
	function clear(){
	}
	
	function compute(){
	}
	
	function save(){
	}
	
	function onSave(){
		//odin.ext.getCmp('grid1').stopEditing();
		var store = Ext.getCmp('grid1').store;
		for(i=0;i<store.data.length;i++){
	  	    if(store.data.itemAt(i).get('check')==true){
	  	       if(store.data.itemAt(i).get('aae140')==""||store.data.itemAt(i).get('ezd001')==""||
	  	       store.data.itemAt(i).get('eac003')==""||store.data.itemAt(i).get('eac003')==null||
	  	       store.data.itemAt(i).get('aae003')==""||store.data.itemAt(i).get('aae003')==null){
				   alert("补缴信息请输入完整！");
				   return ;
			   }
	  	    }
	  	}
   	    odin.getGridJsonData("grid1");
   	    odin.submit(document.SpecialrepayableForm,saveSuccess,null);
	}
var aaz002=null;
	function saveSuccess(response){
		aaz002=response.data;
		//alert("保存成功！");
		//odin.reset();
		odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	function doOtherSucc(btn)
	{
    	if(btn=="ok"){
			var aac001=document.all.aac001.value;
    		if(array_med!=null&&array_med.length>0&&array_med[0]!=0){
    			odin.billPrint("JX01010064","","aaz002 "+aaz002+" aaz159 "+aaz159_m+" aac001 "+aac001+
    			" s1 "+array_med[0]+" e1 "+array_med[1]+" s2 "+array_med[2]+" e2 "+array_med[3]+" s3 "+array_med[4]+" e3 "+array_med[5]+
    			" s4 "+array_med[6]+" e4 "+array_med[7]+" e5 "+array_med[8]+" e6 "+array_med[9],true);//医疗
    		}
    		if(array_old!=null&&array_old.length>0&&array_old[0]!=0){
    			odin.billPrint("JX01010065","","aaz002 "+aaz002+" aaz159 "+aaz159_o+" aac001 "+aac001+
    			" s1 "+array_old[0]+" e1 "+array_old[1]+" s2 "+array_old[2]+" e2 "+array_old[3]+" s3 "+array_old[4]+" e3 "+array_old[5]+
    			" s4 "+array_old[6]+" e4 "+array_old[7]+" e5 "+array_old[8]+" e6 "+array_old[9],true);//养老
    		}
    	}
    	odin.reset();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

