/**
 * 人员合并模块
 * @author 周兆巍
 *
 */
    ////////////获取主人员的信息///////////
    function getMainPersonInfo(){
    	var eac001_zhu=document.all.eac001_zhu.value;
        var aae135_zhu=document.all.aae135_zhu.value;
    	findPersonInfo(eac001_zhu,aae135_zhu,getMainPersonInfoSuccess,getMainPersonInfoFail,true,true);   	
    }
    ////////////////校验人员是主人员回调成功////////////////////////
    function checkEac001IsMainEac001OrNotSuccess(response){
//    	if(response.data==true){
//    		var eac001_zhu=document.all.eac001_zhu.value;
//    	    var aae135_zhu=document.all.aae135_zhu.value;
//    		findPersonInfo(eac001_zhu,aae135_zhu,getMainPersonInfoSuccess,null,true,true);
//    	}else{
//    		odin.alert("该社保编码不含基本医疗，无法做主人员，请输入另外的社保编码校验",doOther);
//    	}
    }
    function doOther(){
    	odin.reset();
    }
    ////////////获取主人员的信息回调成功///////////
    function getMainPersonInfoSuccess(response){
    	document.all.eac001_zhu.value=response.data.eac001;
    	document.all.aae135_zhu.value=response.data.aae135;
    	document.all.aac003_zhu.value=response.data.aac003;  
    	document.all.aac001_zhu.value=response.data.aac001; 
    	document.all.choose_zhu.checked=false;
        document.all.choose_cong.checked=false;
    	getPersonnelInsuranceInfo(response.data.aac001,getMainPersonnelInsuranceInfo,null,true,true);	
    }
    ////////////获取主人员的参保信息回调成功///////////
    function getMainPersonnelInsuranceInfo(response){
  		var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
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
  					
  			ab02Data[i].data.aic020=response.data[i].aic020;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  		    ab02Data[i].data.eac070=response.data[i].eac070;
  			ab02Data[i].data.aac008=response.data[i].aac008;
  			ab02Data[i].data.aac031=response.data[i].aac031;
  			ab02Data[i].data.aic001=response.data[i].aic001;
  			ab02Data[i].data.aae003=response.data[i].aae003;
  			ab02Data[i].data.aab004=response.data[i].aab004;
  		
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.aac013=response.data[i].aac013;
  			ab02Data[i].data.eac066=response.data[i].eac066;
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  		
    }
    
    ////////////获取被合人员的信息///////////
    function getOtherPersonInfo(){
    	var eac001_cong=document.all.eac001_cong.value;
    	var aae135_cong=document.all.aae135_cong.value;
    	checkEac001IsMainEac001OrNot(eac001_cong,checkEac001IsMainEac001OrNotSuccess,checkFail,true,true);
    	findPersonInfo(eac001_cong,aae135_cong,getOtherPersonInfoSuccess,null,true,true);
    }
    function checkFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    ////////////获取被合人员的信息回调成功///////////
    function getOtherPersonInfoSuccess(response){
    	//document.all.eac001_cong.value=response.data.eac001;
    	document.all.aae135_cong.value=response.data.aae135;
    	document.all.aac003_cong.value=response.data.aac003;  
    	document.all.aac001_cong.value=response.data.aac001;
    	document.all.choose_zhu.checked=false;
        document.all.choose_cong.checked=false;
    	getPersonnelInsuranceInfo(response.data.aac001,getOtherPersonnelInsuranceInfo,null,true,true); 	
    }
    ////////////////获取被合人员的参保信息///////////////////////////////   
    function getOtherPersonnelInsuranceInfo(response){
  		var ab02Store=Ext.getCmp("grid2").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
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
  					
  			ab02Data[i].data.aic020=response.data[i].aic020;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  		    ab02Data[i].data.eac070=response.data[i].eac070;
  			ab02Data[i].data.aac008=response.data[i].aac008;
  			ab02Data[i].data.aac031=response.data[i].aac031;
  			ab02Data[i].data.aic001=response.data[i].aic001;
  			
  			ab02Data[i].data.aab004=response.data[i].aab004;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.aac013=response.data[i].aac013;
  			ab02Data[i].data.eac066=response.data[i].eac066;
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);   	
    }
    function query(){  	
    }	
    function compute(){}
    
    function clear(){
    	odin.reset();
    }
    function save(){
    	var eac051=document.all.medId.value;
    	if(eac051==null||eac051==""){
    		odin.alert("没有选择医保待遇人员，将导致医保待遇无法合并.");
    	}else{
    		odin.submit(document.mergeEmployeeForm_ins,saveSuccess,saveFail);
    	}
    }
    function doOther1(btn){
    	if(btn=="ok"){
    		odin.submit(document.mergeEmployeeForm_ins,saveSuccess,saveFail);
    	}else{
    		return false;
    	}
    }
    function saveSuccess(){
    	odin.alert("保存成功,请核查人员的参保，缴费、待遇信息是否正确",doOther2);
    }
    function doOther2(){
    	odin.reset();
    }
    
    function saveFail(response){
    	odin.showErrorMessage(response);
    }
    //////////////////////////////////////////
	function changeMainBox(){
        var choose_zhu=document.all.choose_zhu.checked;
        if(choose_zhu==true){
        	document.all.choose_zhu.checked=true;
        	document.all.choose_cong.checked=false;
        	document.all.medId.value=document.all.aac001_zhu.value;
        }        
	}
	//////////////////////////////////////////////
	function changeOtherBox(){
        var choose_cong=document.all.choose_cong.checked;
        if(choose_cong==true){
        	document.all.choose_zhu.checked=false;
        	document.all.choose_cong.checked=true;
        	document.all.medId.value=document.all.aac001_cong.value; 
        }	
	}
	
   
	
	///////////////////修改人员的参保状态//////////////////////////////
	function updateInsure1(){
		odin.ext.getCmp('grid2').stopEditing();  
		odin.getGridJsonData("grid2"); 
		updateInsure(document.all.grid2Data.value,updateInsureSuccess,null,true,true); 
	}
	function updateInsureSuccess(){
		odin.alert("修改成功",doOther3);
	}
	
	function doOther3(){
    	var eac001_cong=document.all.eac001_cong.value;
    	var aae135_cong=document.all.aae135_cong.value;
    	findPersonInfo(eac001_cong,aae135_cong,getOtherPersonInfoSuccess,null,true,true);		
	}
	
	function getMainPersonInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	

