/**
 * 养老账户合并
 * @author 周兆巍
 */
 
    //////////////////获取当前参保的养老险种信息////////////////////
    var aac001;
    function getOldAgeInsure(response){
        aac001=response.aac001;
        document.all.aac001.value=aac001;
    	getPersonnelInsuranceInfo(aac001,getPersonnelInsuranceInfoSuccess,getPersonnelInsuranceInfoFail,true,true);
    }
    
    ///////////////////////////清屏///////////////////
    function clear(){
    	odin.reset();
    }
    
    /////////////////////保存///////////////////////
    function save(){
    	var grid1Store=Ext.getCmp("grid1").store;
    	var grid2Store=Ext.getCmp("grid2").store;
    	document.all.aaz159_ma.value=grid1Store.data.itemAt(0).get("aaz159");
    	document.all.aaz159_sc.value=grid2Store.data.itemAt(0).get("aaz159");
    	odin.submit(document.mergeOldageAccountForm_acc,saveSuccess,null);
    }
    function saveSuccess(){
    	odin.alert("保存成功，请审核",doOther);
    }
    function doOther(){
    	odin.reset();
    }
    //////////////////获取当前参保的养老险种信息回调成功////////////////////
    var rs;
    function getPersonnelInsuranceInfoSuccess(response){
        rs=response;
  		var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array();
  		if(response.data==""){
  			return false;
  		}
        var i=0;
		ab02Data[i]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[i].data.aaz159=response.data[i].aaz159;
		ab02Data[i].data.aae140=response.data[i].aae140;
		ab02Data[i].data.aae041=response.data[i].aae041;
		ab02Data[i].data.aae042=response.data[i].aae042;			
		ab02Data[i].data.aae180=response.data[i].aae180;
		ab02Data[i].data.aaz289=response.data[i].aaz289;
	    ab02Data[i].data.eac070=response.data[i].eac070;
		ab02Data[i].data.aac008=response.data[i].aac008;
		ab02Data[i].data.aac031=response.data[i].aac031;
		ab02Data[i].data.aae200=response.data[i].aae200;
		ab02Data[i].data.aae003=response.data[i].aae003;
		ab02Data[i].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[i].data.aae036="0";
		}
		ab02Data[i].data.aae031=response.data[i].aae031;
		ab02Data[i].data.aac013=response.data[i].aac013;
		ab02Data[i].data.eac066=response.data[i].eac066;
	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  
  	    ab02Store=Ext.getCmp("grid2").store;
  	    ab02Data=new Array();
        i=1;
        if(response.data.length==1){
        	return false;
        }
	    ab02Data[0]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[0].data.aaz159=response.data[i].aaz159;
		ab02Data[0].data.aae140=response.data[i].aae140;
		ab02Data[0].data.aae041=response.data[i].aae041;
		ab02Data[0].data.aae042=response.data[i].aae042;			
		ab02Data[0].data.aae180=response.data[i].aae180;
		ab02Data[0].data.aaz289=response.data[i].aaz289;
	    ab02Data[0].data.eac070=response.data[i].eac070;
		ab02Data[0].data.aac008=response.data[i].aac008;
		ab02Data[0].data.aac031=response.data[i].aac031;
		ab02Data[0].data.aae200=response.data[i].aae200;
		ab02Data[0].data.aae003=response.data[i].aae003;
		ab02Data[0].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[0].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[0].data.aae036="0";
		}
		ab02Data[0].data.aae031=response.data[i].aae031;
		ab02Data[0].data.aac013=response.data[i].aac013;
		ab02Data[0].data.eac066=response.data[i].eac066;

  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 		    	
    }
    ////////////////////获取当前参保的养老险种信息回调失败////////////////////////
    function getPersonnelInsuranceInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    ///////////////////////更换合并的主从关系/////////////////////////
    function changeMailOldAge(){
    	var response=rs;
  		var ab02Store=Ext.getCmp("grid2").store;
  		var ab02Data=new Array();
  		if(response.data==""){
  			return false;
  		}
        var i=0;
		ab02Data[i]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[i].data.aaz159=response.data[i].aaz159;
		ab02Data[i].data.aae140=response.data[i].aae140;
		ab02Data[i].data.aae041=response.data[i].aae041;
		ab02Data[i].data.aae042=response.data[i].aae042;			
		ab02Data[i].data.aae180=response.data[i].aae180;
		ab02Data[i].data.aaz289=response.data[i].aaz289;
	    ab02Data[i].data.eac070=response.data[i].eac070;
		ab02Data[i].data.aac008=response.data[i].aac008;
		ab02Data[i].data.aac031=response.data[i].aac031;
		ab02Data[i].data.aae200=response.data[i].aae200;
		ab02Data[i].data.aae003=response.data[i].aae003;
		ab02Data[i].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[i].data.aae036="0";
		}
		ab02Data[i].data.aae031=response.data[i].aae031;
		ab02Data[i].data.aac013=response.data[i].aac013;
		ab02Data[i].data.eac066=response.data[i].eac066;
	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  
  	    ab02Store=Ext.getCmp("grid1").store;
  	    ab02Data=new Array();
        i=1;
        if(response.data.length==1){
        	return false;
        }
	    ab02Data[0]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[0].data.aaz159=response.data[i].aaz159;
		ab02Data[0].data.aae140=response.data[i].aae140;
		ab02Data[0].data.aae041=response.data[i].aae041;
		ab02Data[0].data.aae042=response.data[i].aae042;			
		ab02Data[0].data.aae180=response.data[i].aae180;
		ab02Data[0].data.aaz289=response.data[i].aaz289;
	    ab02Data[0].data.eac070=response.data[i].eac070;
		ab02Data[0].data.aac008=response.data[i].aac008;
		ab02Data[0].data.aac031=response.data[i].aac031;
		ab02Data[0].data.aae200=response.data[i].aae200;
		ab02Data[0].data.aae003=response.data[i].aae003;
		ab02Data[0].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[0].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[0].data.aae036="0";
		}
		ab02Data[0].data.aae031=response.data[i].aae031;
		ab02Data[0].data.aac013=response.data[i].aac013;
		ab02Data[0].data.eac066=response.data[i].eac066;

  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 		   	
    }
    ////////////////////撤销更换/////////////////////////////
    function cancelChangeMailOldAge(){
    	var response=rs;
  		var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array();
  		if(response.data==""){
  			return false;
  		}
        var i=0;
		ab02Data[i]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[i].data.aaz159=response.data[i].aaz159;
		ab02Data[i].data.aae140=response.data[i].aae140;
		ab02Data[i].data.aae041=response.data[i].aae041;
		ab02Data[i].data.aae042=response.data[i].aae042;			
		ab02Data[i].data.aae180=response.data[i].aae180;
		ab02Data[i].data.aaz289=response.data[i].aaz289;
	    ab02Data[i].data.eac070=response.data[i].eac070;
		ab02Data[i].data.aac008=response.data[i].aac008;
		ab02Data[i].data.aac031=response.data[i].aac031;
		ab02Data[i].data.aae200=response.data[i].aae200;
		ab02Data[i].data.aae003=response.data[i].aae003;
		ab02Data[i].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[i].data.aae036="0";
		}
		ab02Data[i].data.aae031=response.data[i].aae031;
		ab02Data[i].data.aac013=response.data[i].aac013;
		ab02Data[i].data.eac066=response.data[i].eac066;
	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  
  	    ab02Store=Ext.getCmp("grid2").store;
  	    ab02Data=new Array();
        i=1;
        if(response.data.length==1){
        	return false;
        }
	    ab02Data[0]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[0].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[0].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[0].data.aaz159=response.data[i].aaz159;
		ab02Data[0].data.aae140=response.data[i].aae140;
		ab02Data[0].data.aae041=response.data[i].aae041;
		ab02Data[0].data.aae042=response.data[i].aae042;			
		ab02Data[0].data.aae180=response.data[i].aae180;
		ab02Data[0].data.aaz289=response.data[i].aaz289;
	    ab02Data[0].data.eac070=response.data[i].eac070;
		ab02Data[0].data.aac008=response.data[i].aac008;
		ab02Data[0].data.aac031=response.data[i].aac031;
		ab02Data[0].data.aae200=response.data[i].aae200;
		ab02Data[0].data.aae003=response.data[i].aae003;
		ab02Data[0].data.aae044=response.data[i].aae044;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[0].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[0].data.aae036="0";
		}
		ab02Data[0].data.aae031=response.data[i].aae031;
		ab02Data[0].data.aac013=response.data[i].aac013;
		ab02Data[0].data.eac066=response.data[i].eac066;

  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 		
    }
    

