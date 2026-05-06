	
	var canSave = false; 
	var canSave = true;
	function doSelect(record){
		document.all.aac001.value = record.aac001;
	   	document.all.aac006.value = record.aac006;
		document.all.aac004.value = record.aac004;
		document.all.aac003.value = record.aac003;
		document.all.aae135.value = record.aae135;
		
		var temp = new String(document.all.aac006.value).substr(0,6);
		var aac004 = document.all.aac004.value;
		if(aac004=="1"){
			document.all.retireYM.value=Date.addMonthYM(temp,60*12);
		}else{
			document.all.retireYM.value=Date.addMonthYM(temp,50*12);
		}
	
		var aac001 = document.all.aac001.value;
		checkCanReg(aac001,checkCanRegSuccess,checkCanRegFail);
	}
	
	function checkCanRegSuccess(response){
		document.all.ajc090.value=response.data.ajc090;
		document.all.aae013.value=response.data.aae013;
		//odin.setSelectValue("ejc015","0"); 
		document.all.ejc015.value="0";
		var aac001 = document.all.aac001.value;
		retrieveOwe(aac001,retrieveOweSuccess,null);
	}
	
	function checkCanRegFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function retrieveOweSuccess(response){
		var aac001 = document.all.aac001.value;
//		if(response.data.length>0){
//			var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:25");
//			if(rs){
//	    		calcTotalMonths(aac001,calcTotalMonthsSuccess,calcTotalMonthsFail);
//	       	}else{
//	    		odin.reset();
//	        }
//		}else {
			calcTotalMonths(aac001,calcTotalMonthsSuccess,calcTotalMonthsFail);
//		}
	}
	
	function calcTotalMonthsFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function calcTotalMonthsSuccess(response){
		document.all.ajc092.value=response.data.ajc092;
		document.all.ejc006.value=response.data.ejc006;
		document.all.ajc059.value=0;
		document.all.aab001.value=response.data.aab001;
   		aab001Change();
		var payFeeLst=response.data.payFeeLst;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var itemData = new Array(payFeeLst.length);		
    	for(var i=0;i<payFeeLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.aaz001 = payFeeLst[i].aaz001;
			itemData[i].data.aab001 = payFeeLst[i].aab001;
			itemData[i].data.aab004 = payFeeLst[i].aab004;
			itemData[i].data.flag = payFeeLst[i].flag;			
			//对以前做过失业登记的人显示失业登记
			if(payFeeLst[i].flag=='1'){
				itemData[i].data.ejc013="02";
			}else{
				itemData[i].data.ejc013="";
			}
			//加杠
			itemData[i].data.aae041 = new String(parseInt(new String(payFeeLst[i].aae041).substr(0,4)))+"-"+(new String(payFeeLst[i].aae041)).substr(4,2);		
			itemData[i].data.aae042 = new String(parseInt(new String(payFeeLst[i].aae042).substr(0,4)))+"-"+(new String(payFeeLst[i].aae042)).substr(4,2);
			
			itemData[i].data.ajc092 = payFeeLst[i].ajc092;
			itemData[i].data.ejc006 = payFeeLst[i].ejc006;
		}
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	
		
		var aac001 = document.all.aac001.value;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		
	 	document.all.eje002.value="1";
	 	document.all.aae145.value="11";
	 	document.all.aae008.value="6000";
	 	
	 	
	 	var eje002=document.all.eje002.value;
		//calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);	
		document.all.ajc092.value=0;
		document.all.ejc006.value=0;
	
	}
	
	function calcUnemploymentBenefitFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function calcUnemploymentBenefitSuccess(response){
		
		document.all.aaa222.value=response.data.aaa222;//本次核定失业金
		//document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
		document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		document.all.eac046.value= response.data.eac046;
		
		if(response.data.ajc097>=24){
			document.all.ajc097.value=24;
		}
		
		//document.all.aaa111.value= response.data.aaa111;
		document.all.ejc017.value= response.data.ejc017;
		
		document.all.ajc151.value= response.data.ajc151;
		//加杠
//		document.all.eae007.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
//		document.all.eae007t.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
//
//		
//		if(document.all.retireYM.value<response.data.eae008){
//			document.all.eae008.value=new String(parseInt(new String(document.all.retireYM.value).substr(0,4)))+"-"+(new String(document.all.retireYM.value)).substr(4,2);		
//			document.all.eae008t.value=new String(parseInt(new String(document.all.retireYM.value).substr(0,4)))+"-"+(new String(document.all.retireYM.value)).substr(4,2);		
//		
//		}else{		
//			document.all.eae008.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);
//			document.all.eae008t.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);		
//			
//		}
		canSave = true;
		
		//document.all.ejc001.value = "";   
		var ejc004 = "01";
	 	document.all.eje002.value="1"; 	
    	var eje002 = document.all.eje002.value;
	//	getEjc001(ejc004,eje002,succEjc001,failEjc001);
	
	}
	
	
	function flagOncheck(){
		if(document.all.ajc092.value == "0"){
			if(!document.all.flag.checked){
				document.all.flag.checked=true;
				return;
			}
		}
		  
		canSave = false;
		  
		var ejc004 = document.all.ejc004.value;
		if(ejc004 == null || ejc004 == ""){
    		return; 
    	}
    	
    	if(document.all.flag.checked){
	 		document.all.eje002.value="1";
	 	}else{
	 		document.all.eje002.value="0";
	 	} 
    	
    	var eje002 = document.all.eje002.value;
	//	getEjc001(ejc004,eje002,succEjc001,failEjc001);
		
	}
		
		
	function beFore(e){
		var field = e.field;//变更列列名
		var grid = e.grid;
		 var row = e.row;
		var rowData = grid.store.getAt(row);
		if(field=='ejc013'){			
			if(rowData.get('flag')=='1'){
				e.cancel = true;
			}else{
				e.cancel = false;
			}			
		}	
	}
	
	function doCount(e){
		var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        var grid = e.grid;
        var row = e.row;
        var column = e.column;
		var rowData = grid.store.getAt(row);
         odin.afterEditForEditGrid(e);
          var ajc092;
          var ejc006;
          
        if(field=='ajc092')
        {   	
//        	 ajc092=document.all.ajc092.value;
//        	 ajc092=parseInt(ajc092)+parseInt(value)-parseInt(originalValue);
        	 
        	 	var 	cc=0;
        	 	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
						if((grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null) && grid22.data.itemAt(i).get('flag')!='1' )  { 
								//城镇						
									cc=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(cc);																						
							}   	
     	  			}     	
     	  			document.all.ajc092.value=cc;	
        
        }
        
        if(field=='ejc006')
        {
//        	ejc006=document.all.ejc006.value;
//        	ejc006=parseInt(ejc006)+parseInt(value)-parseInt(originalValue);
        	
        	var 	dd=0;
        	var grid22=Ext.getCmp('gridItem').store;
					for(var i=0;i<grid22.data.length;i++){
					if((grid22.data.itemAt(i).get('ejc013')!='01' || grid22.data.itemAt(i).get('ejc013')==null) && grid22.data.itemAt(i).get('flag')!='1' )  { 							
								//农村
									dd=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(dd);																		
							}   	
     	  			}     	
     	  			document.all.ejc006.value=dd;		
        }
        
         if(field=='ejc013') {  		     		
        			var grid22=Ext.getCmp('gridItem').store;
        			var 	aa=0,bb=0;
					for(var i=0;i<grid22.data.length;i++){
					if(grid22.data.itemAt(i).get('ejc013')!=null  && grid22.data.itemAt(i).get('ejc013')!=''  && grid22.data.itemAt(i).get('ejc013')!='01'  && grid22.data.itemAt(i).get('flag')!='1')  { 
								//城镇						
									aa=parseInt(grid22.data.itemAt(i).get('ajc092'))+parseInt(aa);							
								//农村
									bb=parseInt(grid22.data.itemAt(i).get('ejc006'))+parseInt(bb);																		
							}   	
     	  			}     	
     	  			document.all.ajc092.value=aa;	
     	  			document.all.ejc006.value=bb;		
        }
        
 
        odin.afterEditForEditGrid(e);
        canSave = false;
	}
	
	
	function countmoney(){	
		    if(field=='ejc013') {     
        		if((rowData.get('ejc013')!='01'))  {      		
        			var grid =Ext.getCmp('gridItem').store;
					for(var i=0;i<grid.data.length;i++){							
						ajc092=parseFloat(grid.data.itemAt(i).get('ajc092'))+parseFloat(ajc092);					
						document.all.ajc092.value=ajc092;							
							
						ejc006=parseFloat(grid.data.itemAt(i).get('ejc006'))+parseFloat(ejc006);					
						document.all.ejc006.value=ejc006;		
														
				}   	
        	}     	
        }
	}
	
	function save(){
		
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		} 	
	 	document.all.eje002.value="1";
  		var data=odin.getGridJsonData("gridItem");
  		
//  		document.all.eae007.value=parseInt(new String(document.all.eae007.value).substr(0,4)+new String(document.all.eae007.value).substr(5,2));
//  		document.all.eae008.value=parseInt(new String(document.all.eae008.value).substr(0,4)+new String(document.all.eae008.value).substr(5,2));


		return_ejc001();
    	
    } 
    
  function return_ejc001(){	
  	
    	var ejc004=document.all.ejc004.value;
    	returnejc001(ejc004,returnejc001Success,failEjc001);
    	
    } 
    
  function returnejc001Success(response){ 	
    	document.all.ejc001.value=response.data;
    	if(!canSave){
    		odin.alert("保存按钮请不要点击多次");
			return;
    	}
    	odin.submit(document.unemploymentReg1Form,doSuccess,null);
    	
    }
    
    
    
    
    
    function doSuccess(response){
        alert("失业登记成功！");
       
		print1(response.data);

		odin.reset();
    }
    
	function print1(aaz002){
		if(confirm("是否打印农民工合同制工人一次性生活补助发放单？")){
			odin.billPrint("JX02010130","","YWRZID "+aaz002,true);
		}
		if(confirm("是否打印新失业证第2-3页？")){
			odin.billPrint("JX02010091","","YWRZID "+aaz002+" MKBM 1",true);
		}
		if(confirm("是否打印新失业证第4-5页？")){
			odin.billPrint("JX02010093","","YWRZID "+aaz002+" MKBM 1",true);
		}
		if(confirm("是否打印新失业证第6页？")){
			odin.billPrint("JX02010094","","YWRZID "+aaz002+" MKBM 1",true);
		}
		
	
		
		
	}
	function print2(aaz002){
		if(confirm("是否打印嘉兴市失业人员登记表？")){
			odin.billPrint("JX02010019","","YWRZID "+aaz002+" MKBM 1",true);
		}
		if(confirm("是否打印嘉兴市失业人员保险手册？")){
			odin.billPrint("JX02010020","","YWRZID "+aaz002+" MKBM 1",true);
		}	
		
				
		
	
			
	}
    
    function doReset(){
    	odin.reset();
    }
	
	function ejc004Change(){
//    	document.all.ejc001.value = "";   
//		var ejc004 = document.all.ejc004.value;
//		if(ejc004 == null || ejc004 == ""){
//    		return; 
//    	}
//
//	 	document.all.eje002.value="1"; 	
//    	var eje002 = document.all.eje002.value;
	//	getEjc001(ejc004,eje002,succEjc001,failEjc001);
	}
	
//	function succEjc001(response){
//		document.all.ejc001.value = response.data;
//	}
	
	function failEjc001(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doClear(){
		odin.reset();
	}

	function ajc090Date(obj){
		var ajc090=document.all.ajc090.value;
		if(controlDate(obj,ajc090.length)==false){
			document.all.ajc090.value="";
		}	
	}

	function ejc001Change(){
		var ejc001 = document.all.ejc001.value;
		if(ejc001 == null || ejc001 == ""){
    		return; 
    	}
    	
	 	document.all.eje002.value="1";
	
	 	var eje002 = document.all.eje002.value;
    	checkIDIsNotExist(ejc001,eje002,checkIDIsNotExistSucc,checkIDIsNotExistFail);
	}

	function checkIDIsNotExistFail(response){
		odin.showErrorMessage(response);
		document.all.ejc001.value="";	
	}

	function checkIDIsNotExistSucc(response){
	
	}
	
	function eab035Change(){
		var eab035 = document.all.eab035.value;
		if(eab035 == null || eab035 == ""){
    		return; 
    	}
		filter="aaa105='"+eab035+"'";
		odin.loadDataForSelectStore('eab036','EAB036',null,filter);
		odin.setSelectValue("eab036","");
	}
	
	function ajc059Cchange(){
		canSave = false;
	}
	
	function eae007Change(){
		var eae007=document.all.eae007.value;
		eae007=parseInt(new String(eae007).substr(0,4)+new String(eae007).substr(5,2));
		var eae008=document.all.eae008.value;
		var ajc097=document.all.ajc097.value;
		
		var aa=Date.addMonthYM(Number(eae007),(Number(ajc097)-1));
	
		document.all.eae008.value=new String(parseInt(new String(aa).substr(0,4)))+"-"+(new String(aa)).substr(4,2);
		
		
	}
	
	function eae008Change(){
		var eae007=document.all.eae007.value;
		var eae008=document.all.eae008.value;
		var ajc097=document.all.ajc097.value;
		if((eae008-eae007)>(Number(ajc097)-1)){
			alert("待遇享受终止年月超过范围");
			document.all.eae008.value="";
		}else if(eae008<eae007){
			alert("终止年月小于开始年月");
			document.all.eae008.value="";
		}
	}

	function query(){}
	function clear(){}
		
	function compute(){
		var aac001 = document.all.aac001.value;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		
	 	document.all.eje002.value="1";
	 	document.all.aae145.value="21";
	 	
		if(aac001!=null && aac001!=""){
			var eje002 = document.all.eje002.value;
			calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);
		}
	}
	
	
	/////////////添加////////////
 function doAdd(){
    	odin.addGridRowData('gridItem',{ejc013:'',aaz001:0,aab001:0,aab004:"",aae041:000000,aae042:00,ajc092:0,ejc006:0});  
    	canSave=false;
 }
	/////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
    	var grid=Ext.getCmp('gridItem').store;
    	var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
    	
    	var ajc092_del=records[0].get('ajc092');
    	var ejc006_del=records[0].get('ejc006');
    	
    	var ajc092=document.all.ajc092.value;
    	var ejc006=document.all.ejc006.value;
    	
    	document.all.ajc092.value=parseInt(ajc092) -ajc092_del;
    	document.all.ejc006.value=parseInt(ejc006) -ejc006_del;
    	
    	
    	
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}    
	}  	
	
	
	
	
	
	
	
	

