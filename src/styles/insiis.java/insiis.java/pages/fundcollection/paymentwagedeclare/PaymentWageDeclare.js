/**
 * 缴费基数申报模块
 * @author 周兆巍
 *
 */
    ////////////////////获取人员申报信息///////////////////////
    function getPersonPaymentAllInfo(response){
    	var aac001=response.aac001;
    	if(aac001==""||aac001=="null"||aac001==null){
    		alert("获取人员基本信息失败！！！");
    		return false;
    	}
    	getPersonPaymentInfo(aac001,getPersonPaymentInfoSuccess,failfun,true,true);
    }
    
    /////////////////////获取人员申报信息回调成功///////////////////////////
    function getPersonPaymentInfoSuccess(response){
    	document.all.aae180_lastyear.value=response.data.aae180_lastyear;//上年总工资
    	document.all.eac003_lastyear.value=response.data.eac003_lastyear;//上年缴费月数
    	document.all.aac040_lastyear.value=response.data.aac040_lastyear;//上年平均工资
    	document.all.aae180.value=response.data.aae180;//当年总工资
    	document.all.eac003.value=response.data.eac003;//当年缴费月数
    	document.all.aac040.value=response.data.aac040;//当年平均工资
    }
    
    ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function beforeTabChange(tabPanel,newTab,currentTab){
        //alert(newTab.getId());ta
        if(newTab.getId()=="tab2"){//变动信息
            tab="tab2";
            if(aac001!=null&&aac001!=""&&tab2Clicked==false){
                getPersonArchiveQuery(aac001,getPersonArchiveQuerySuccess,getPersonArchiveQueryFail);
                tab2Clicked=true;
                aac001_old=aac001;
            }
        }
    }
    /////////////////////////////////////////////////
    function clear(){
    	odin.reset();
    }
    ///////////////////////////////////////////////////////
    function save(){
    	odin.submit(document.paymentWageDeclareForm_fun,savePaymentWageDeclareSuccess,failfun,true,true)
    }
    
    ////////////////////////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aac001+");'>"+value+"</a>";
	   }   
	} 
	
	function changeEac108 (value, params, record,rowIndex,colIndex,ds){
       var eac108=record.data.eac108;
	   if(eac108=="0"){
	      return "未启用";
	   }else{
	      return "已经启用";
	   } 		
	}
	
	function openWindow(aac001){
		getPersonPaymentInfo(aac001,getPersonPaymentInfoSuccess,failfun,true,true);
	}  
	
	function getPersonPaymentInfoSuccess(response){
		alert("  上年总工资: "+response.data.aae180_lastyear+"\n"+"上年缴费月数: "+
		response.data.eac003_lastyear+"\n"+"上年平均工资: "+response.data.aac040_lastyear);
	}
	
	function savePaymentWageDeclareSuccess(){
		odin.alert("保存成功！",doOther);
	}
	
	function doOther(){
		odin.reset();
	}
	
	


