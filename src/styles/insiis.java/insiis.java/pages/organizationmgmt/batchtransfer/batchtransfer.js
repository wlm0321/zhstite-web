/**
 * 单位人员批量转移
 * @author 周兆巍
 *
 */
	//////////////////单位查询成功后执行方法///////////////////////////
	function getPersonInfo(response){
		var aaz001_to="";
		if(response!=null){	  
	        aaz001_to=response.data.aaz001;
	        document.all.aaz001_to.value=aaz001_to;
		}
		document.all.eab001_from.value=document.all.eab001.value;
	    var aaz001_from=document.all.aaz001_from1.value;
	    document.all.aaz001_from.value=aaz001_from;
        if(aaz001_from!=""){
        	//取与特定单位建立了委托关系的所有人员的基本信息
            if(aaz001_from==document.all.aaz001_to.value){
            	alert("原单位编码和目标单位编码相同，请确认！");
            	return false;
            }
            getPersonInfoByAaz001(aaz001_from,getPersonInfoByAaz001Success,getPersonInfoByAaz001Fail);                         
        }
        if(aaz001_to!=""){
            //获取单位相应的险种信息
            if(aaz001_to==document.all.aaz001_from.value){
            	alert("目标单位编码和原单位编码相同，请确认！");
            	return false;
            }
            getOrgInsureInfo(aaz001_to,getOrgInsureInfoSuccess,getOrgInsureInfoFail);                
        }      
	}
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch(); 
    	getPersonInfo(rs);
    }
	/////////////////////取人员信息回调函数成功///////////////////////////
	function getPersonInfoByAaz001Success(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({});
  			ac01Data[i].data.check=true;	
  			ac01Data[i].data.eac001=response.data[i].eac001;
  			ac01Data[i].data.aac001=response.data[i].aac001;
  			ac01Data[i].data.aae135=response.data[i].aae135;
  			ac01Data[i].data.aac003=response.data[i].aac003;
  			ac01Data[i].data.aac004=response.data[i].aac004;
  			ac01Data[i].data.aac007=response.data[i].aac007;
  			ac01Data[i].data.aac006=response.data[i].aac006;
  			ac01Data[i].data.aac009=response.data[i].aac009;
  			ac01Data[i].data.aac012=response.data[i].aac012;
  			ac01Data[i].data.aac013=response.data[i].aac013;
  		} 
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data);	
	}
	/////////////////////取人员信息回调函数失败/////////////////////////
	function getPersonInfoByAaz001Fail(response){
        odin.showErrorMessage(response);
        odin.reset();
	}
	
	///////////////////获取单位相应的险种信息回调成功//////////////////////
	function getOrgInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		var date=new Date();
        var year=date.getYear();
        var month=date.getMonth()+1;
        var day=date.getDate();
        if(month<10){
          month="0"+month;
        }
        if(day<10){
          day="0"+day;
        }
        var time=year+"-"+month+"-"+day;
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;	
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.eac066=response.data[i].eac066;
  			ab02Data[i].data.aae180=response.data[i].aae180;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aac033=time;
  			ab02Data[i].data.eaz036="";
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aab453=response.data[i].aab453;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);	
  		//reOperationAc01Grid();	
	}
	function reOperationAc01Grid(){
		   var grid = Ext.getCmp("ac01");
	   	   grid.colModel.setRenderer(1,function(value, params, record,rowIndex,colIndex,ds)
	   	   {var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
	       });
	       odin.getGridJsonData("ac01");
	       var ac01Data=document.all.ac01Data.value;
	       odin.setGridJsonData('ac01','ac01Data');
	}
	
	///////////////////获取单位相应的险种信息回调失败//////////////////////
	function getOrgInsureInfoFail(response){
        odin.showErrorMessage(response);
        odin.reset();		
	}
    /////////////////保存单位人员批量转移操作///////////////////////
    function save(){
    	 if(document.all.insureFlag.value=="old"){
    	 	var aaz001_from=document.all.aaz001_from.value;
    	 	var aaz001_to = document.all.aaz001_to.value;
    	 	checkTwoOrganizationInsureState(aaz001_from,aaz001_to,checkTwoOrganizationInsureStateSuccess,null,true,true);
    	 }else{
	    	 var qianfeiFlag=document.all.qianfeiFlag.value; 
	    	 if(qianfeiFlag){
	          alert("原单位存在欠费，不允许做人员的批量转移");
	          return false;    	 	
	    	 }
	    	 document.all.eab001_from.value=document.all.eab001_from1.value;
	    	 document.all.aae044_from.value=document.all.aae044_from1.value;
	    	 document.getElementById("org").style.display=""; 
	    	 odin.ext.getCmp('ab02').stopEditing(); 
	    	 odin.ext.getCmp('ac01').stopEditing(); 
	    	 odin.getGridJsonData("ac01"); 
	    	 odin.getGridJsonData("ab02");     
	         odin.submit(document.batchTransferForm_org,saveSuccess,saveFail);      	 	
    	 }

    }
    function checkTwoOrganizationInsureStateSuccess(response){
    	 if(response.data==false){
 	          alert("原单位与目标单位的参保信息不一致，无法将原单位的人员转移后参保情况与原单位相同，请转移条件或者修改单位的参保情况。");
	          return false;   	 	
    	 }else{
 	    	 var qianfeiFlag=document.all.qianfeiFlag.value; 
	    	 if(qianfeiFlag){
	          alert("原单位存在欠费，不允许做人员的批量转移");
	          return false;    	 	
	    	 }
	    	 document.all.eab001_from.value=document.all.eab001_from1.value;
	    	 document.all.aae044_from.value=document.all.aae044_from1.value;
	    	 document.getElementById("org").style.display=""; 
	    	 odin.ext.getCmp('ab02').stopEditing(); 
	    	 odin.ext.getCmp('ac01').stopEditing(); 
	    	 odin.getGridJsonData("ac01"); 
	    	 odin.getGridJsonData("ab02");    
	         odin.submit(document.batchTransferForm_org,saveSuccess,saveFail);        	 	
    	 }
    }
    function saveSuccess(response)
    {   
    	if(response.data=='ok'){
    		odin.alert('保存成功',doOther);
    	}else{
    		odin.error("保存未完全成功,未转移的人员信息"+response.data,doOther);
    		return ;
    	}
  		 		
    }
    function doOther(btn)
    {
        odin.reset();
    }
    function saveFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }  	
    function query(){}
    function clear(){
      odin.reset();
    }
    function compute(){}
    
    ///////////////////////转移后参保情况与原单位相同/////////////////
    function changeOldInsure(){
        var oldinsure=document.all.oldinsure.checked;
        if(oldinsure==true){
        	document.all.oldinsure.checked=true;
        	document.all.newinsure.checked=false;
        	document.all.insureFlag.value="old";
        }else{
        	if(document.all.newinsure.checked==false){
        		document.all.insureFlag.value="old";
        	}
        }      	
    }
    ///////////////////////转移后参保情况与目标单位相同/////////////////
    function changeNewInsure(){
        var newinsure=document.all.newinsure.checked;
        if(newinsure==true){
        	document.all.oldinsure.checked=false;
        	document.all.newinsure.checked=true;
        	document.all.insureFlag.value="new";
        }else{
        	if(document.all.oldinsure.checked==false){
        		document.all.insureFlag.value="old";
        	}        	
        }      	
    }
    /////////////////////移退休人员到目标单位////////////////////
    function changeTransfer(){
        var transferretire=document.all.transferretire.checked;
        if(transferretire==true){
        	document.all.retireFlag.value="1";
        }else{
        	document.all.retireFlag.value="0";
        }   	
    }
    
    
    

