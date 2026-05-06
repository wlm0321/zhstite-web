/**
 * 现金支付查询
 * @author 周兆巍
 */

    function clear(){
    	odin.reset();
    }
    
    function getAac001(response){
    	document.all.aac001.value=response.aac001;
    }
    
    function getOrgInsureInfo(response){
    	document.all.aaz001.value=response.data.aaz001;
    }
    
    function query(){
    	var aac001=document.all.aac001.value;
    	var aaz001=document.all.aaz001.value;
    	var aaa121=document.all.aaa121.value;
    	var aae117=document.all.aae117.value;
    	var begin_date=document.all.begin_date.value;
    	var end_date=document.all.end_date.value;
    	getCashPaymentInfo(aac001,aaz001,aaa121,aae117,begin_date,end_date,getCashPaymentInfoSuccess,null,true,true);
    }
    ///////////////////////////////////////////
	function getCashPaymentInfoSuccess(response){
		var ad11Store = Ext.getCmp('ad11list').store;
			if (response.data != null && response.data !='') {
				var ad11Data = Array(response.data.length);
				for (var i = 0; i < response.data.length; i++) {
					ad11Data[i] = new Ext.data.Record({});
					ad11Data[i].data.ead001 = response.data[i].ead001;
					ad11Data[i].data.aaa121 = response.data[i].aaa121;
					ad11Data[i].data.aae002 = response.data[i].aae002;
					ad11Data[i].data.aae044 = response.data[i].aae044;
					ad11Data[i].data.aac001 = response.data[i].aac001;
					ad11Data[i].data.aaz001 = response.data[i].aaz001;
					ad11Data[i].data.aac003 = response.data[i].aac003;
					ad11Data[i].data.aae145 = response.data[i].aae145;
					ad11Data[i].data.ead031 = response.data[i].ead031;
					ad11Data[i].data.aae008 = response.data[i].aae008;
					ad11Data[i].data.aae009 = response.data[i].aae009;
					ad11Data[i].data.aae010 = response.data[i].aae010;
					ad11Data[i].data.aae011 = response.data[i].aae011;
					ad11Data[i].data.aae117 = response.data[i].aae117;
					ad11Data[i].data.aae036 = odin.Ajax.formatDateTime(response.data[i].aae036);
					ad11Data[i].data.ead184 = response.data[i].ead184;
					ad11Data[i].data.aae136 = response.data[i].aae136;
					if(response.data[i].ead185!=null){
					    ad11Data[i].data.ead185 = odin.Ajax.formatDateTime(response.data[i].ead185);
					}
				}
				ad11Store.removeAll();
				ad11Store.add(ad11Data);
			}else{
				ad11Store.removeAll();	
			}
	}  
	
	//////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    } 
    function compute(){} 
    function save(){}
    
    function changeDate1(obj){
    	var begin_date=document.all.begin_date.value;
    	if(controlDate(obj,begin_date.length)==false){
    		document.all.begin_date.value="";
    	}
    }
    
    function changeDate2(obj){
    	var end_date=document.all.end_date.value;
    	if(controlDate(obj,end_date.length)==false){
    		document.all.end_date.value="";
    	}
    }
    
	function billPrintData(){
		var aac001=document.all.aac001.value;
		var aaz001=document.all.aaz001.value;
		var aaa121=document.all.aaa121.value;
		var aae117=document.all.aae117.value;
		var begin_date=document.all.begin_date.value;
		var end_date=document.all.end_date.value;
	 	if(aac001==""){
	 		aac001="*";
	 	}
	 	if(aaz001==""){
	 		aaz001="*";
	 	}
	 	if(aaa121==""){
	 		aaa121="*";
	 	}
	 	if(aaa121=="T1"){
	 		aaa121="T1000";
	 	}
	 	if(aaa121=="T2"){
	 		aaa121="T2000";
	 	}
	 	if(aaa121=="T4"){
	 		aaa121="T4000";
	 	}
	 	if(aae117==""){
	 		aae117="*";
	 	}
	 	if(begin_date==""){
	 		begin_date="*";
	 	}
	 	if(end_date==""){
	 		end_date="*";
	 	}			 	
	 	odin.billPrint("YW01039027",""," aac001 "+aac001+" aaz001 "+aaz001+" aaa121 "+aaa121+" aae117 "+aae117+" begin_date "+begin_date+" end_date "+end_date,true);
	}

