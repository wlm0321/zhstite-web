/**
 * 医保查询
 * @author 周兆巍
 */	

     ///////////////////查询人员累计信息///////////////////////
     var aac001;//人员ID
     var aac001_old;
     var aae001;//年度
     var tab;
     function getMedicalAccumulativeInfos(){
          aac001=document.all.aac001.value;
          tab=document.all.tab.value;
          var medicalAccountState=null;
		  if(aac001_old==null||aac001_old==""){
		  	 aac001_old=aac001;
		  }
          var year =document.all.year.value;
		  document.all.k097.value="";
		  document.all.k098.value="";
		  document.all.k099.value="";
		  document.all.k100.value="";
		  document.all.k101.value="";
		  document.all.k102.value="";
		  document.all.k200.value="";
		  document.all.k201.value="";
		  document.all.k202.value="";
		  document.all.k203.value="";
		  document.all.k204.value="";
		  document.all.k205.value="";
		  document.all.k206.value="";  
		  document.all.k207.value="";
		  document.all.k208.value="";
		  document.all.k209.value="";
		  document.all.k300.value="";
		  document.all.k301.value="";
		  document.all.k302.value="";
		  document.all.k303.value="";
		  document.all.k304.value="";
		  document.all.k305.value="";
		  document.all.k400.value="";
		  document.all.k401.value="";
		  document.all.k402.value=""; 
		  document.all.k403.value="";
		  document.all.k404.value="";
		  document.all.k501.value="";
		  document.all.k502.value="";
          if(year==""){
              year=0;
          }
          if(tab=="tab6"){
          	  medicalAccountState="city";
          }else{
          	  medicalAccountState="country";
          }
          getMedicalAccumulativeInfo(aac001,year,medicalAccountState,getMedicalAccumulativeInfoSuccess,getMedicalAccumulativeInfoFail);
          
     }
    
     function getMedicalAccumulativeInfoSuccess(response){
  		for(var i=0;i<response.data.kc40Lst.length;i++){		
  		var aka037=response.data.kc40Lst[i].aka037;
  		var ake053=response.data.kc40Lst[i].ake053;
	  		switch (aka037){ 		   
	           case "097" : document.all.k097.value=ake053;break;
	  		   case "098" : document.all.k098.value=ake053;break;
	  		   case "099" : document.all.k099.value=ake053;break;
	  		   case "100" : document.all.k100.value=ake053;break;
	           case "101" : document.all.k101.value=ake053;break;
	  		   case "102" : document.all.k102.value=ake053;break;
	  		   case "200" : document.all.k200.value=ake053;break;
	  		   case "201" : document.all.k201.value=ake053;break;
	  		   case "202" : document.all.k202.value=ake053;break;
	           case "203" : document.all.k203.value=ake053;break;
	  		   case "204" : document.all.k204.value=ake053;break;
	  		   case "205" : document.all.k205.value=ake053;break;
	  		   case "206" : document.all.k206.value=ake053;break;  
	           case "207" : document.all.k207.value=ake053;break;
	  		   case "208" : document.all.k208.value=ake053;break;
	  		   case "209" : document.all.k209.value=ake053;break;
	  		   case "300" : document.all.k300.value=ake053;break;
	           case "301" : document.all.k301.value=ake053;break;
	  		   case "302" : document.all.k302.value=ake053;break;
	  		   case "303" : document.all.k303.value=ake053;break;
	  		   case "304" : document.all.k304.value=ake053;break;
	           case "305" : document.all.k305.value=ake053;break;
	  		   case "400" : document.all.k400.value=ake053;break;
	  		   case "401" : document.all.k401.value=ake053;break;
	  		   case "402" : document.all.k402.value=ake053;break; 
	  		   case "403" : document.all.k403.value=ake053;break;
	           case "404" : document.all.k404.value=ake053;break;
	  		   case "501" : document.all.k501.value=ake053;break;
	  		   case "502" : document.all.k502.value=ake053;        		   		     		   
	  		}
	  	}
	  	if(response.data.kc40Lst.length>0){
	        document.all.year.value=response.data.kc40Lst[0].aae001;	
	        document.all.aae001.value=response.data.kc40Lst[0].aae001;
	    }
      } 
      function getMedicalAccumulativeInfoFail(response){
            odin.showErrorMessage(response);
      }
      ///////////////////获取人员医保账户明细////////////////////////
      function getMedicalAccountInfos(){
      	   var aac001=document.all.aac001.value;
           var aae036beg=document.all.aae036beg.value;
           var aae036end=document.all.aae036end.value;
           var aae001=document.all.aae001.value;
           if(tab=="tab6"){
          	   medicalAccountState="city";
           }else{
          	   medicalAccountState="country";
           }
           if(aac001!=""){ 
           	   if(aae001==null||aae001==""){
           	   	 aae001=0;
           	   }
               getMedicalAccountListInfo(aac001,aae001,aae036beg,aae036end,medicalAccountState,getMedicalAccountListInfoSuccess,failfun);
           }
//         var querySQL="select * from ac59 a where";
//         if(aac001!=""){
//            querySQL=querySQL+" a.aac001="+aac001+"";
//         }
//         if(aae001!=""){
//            querySQL=querySQL+"and a.aae001="+aae001+"";
//         }  
//         if(aae036beg!=""){
//         	querySQL=querySQL+"and to_number(to_char(a.aae036,'yyyy-mm-dd'))>to_number(to_char("+aae036beg+",'yyyy-mm-dd'))";
//         }
//         odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
      }
      function getMedicaltreatment(){
      	   var aac001=document.all.aac001.value;
           if(tab=="tab6"){
          	   medicalAccountState="city";
           }else{
          	   medicalAccountState="country";
           }
           if(aac001!=""){ 
           	   if(aae001==null||aae001==""){
           	   	 aae001=0;
           	   }
               getMedicalTreatmentInfo(aac001,medicalAccountState,getMedicalTreatmentInfoSuccess,null,true,true)
           }      	
      }
      ///////////////////获取医保年度参数回调成功//////////////////////////	 
      function getMedicalYearParaSuccess(response){
     	 document.all.year.value=response.data;
     	 document.all.aae001.value=response.data;
     	 aae001=response.data;;
      }
      ///////////////////获取医保年度参数回调失败//////////////////////////	 
      function getMedicalYearParaFail(response){
     	 odin.showErrorMessage(response);
      }   
      ///////////////////////获取人员医保明细信息回调成功//////////////////////////   
      function getMedicalAccountListInfoSuccess(response){
   		 var ac59Store=Ext.getCmp("ac59").store;
  		 var ac59Data=new Array(response.data.ac59Lst.length);
  		 for(var i=0;i<response.data.ac59Lst.length;i++){
  			ac59Data[i]=new Ext.data.Record({});
            ac59Data[i].data.aae001=response.data.ac59Lst[i].aae001;//社保年度
            ac59Data[i].data.aae140=response.data.ac59Lst[i].aae140;//险种类型
            ac59Data[i].data.aaa097=response.data.ac59Lst[i].aaa097;//账户收支类型
            ac59Data[i].data.eke078=response.data.ac59Lst[i].eke078;//历年金额
            ac59Data[i].data.aae019=response.data.ac59Lst[i].aae019;//当年金额
            ac59Data[i].data.eke011=response.data.ac59Lst[i].eke011;//前账户余额
            ac59Data[i].data.eke012=response.data.ac59Lst[i].eke012;//现账户余额        
            ac59Data[i].data.heji=response.data.ac59Lst[i].heji;//合计金额  
            ac59Data[i].data.eke076=response.data.ac59Lst[i].eke076;//前历年帐户金额
            ac59Data[i].data.eke077=response.data.ac59Lst[i].eke077;//现历年帐户余额      
            ac59Data[i].data.eac004=response.data.ac59Lst[i].eac004;//计息积数
            ac59Data[i].data.eac003=response.data.ac59Lst[i].eac003;//缴费月数        
            ac59Data[i].data.aae011=response.data.ac59Lst[i].aae011;//经办人 
            ac59Data[i].data.aae036=odin.Ajax.formatDateTime(response.data.ac59Lst[i].aae036);//经办时间
            ac59Data[i].data.aae013=response.data.ac59Lst[i].aae013;//备注     	 			
  		 }
  		 ac59Store.removeAll();
  		 ac59Store.add(ac59Data);      	 
      }
      ////////////////////////获取人员医保待遇明细成功///////////////////////
      function getMedicalTreatmentInfoSuccess(response){
   		 var kc51Store=Ext.getCmp("kc51").store;
  		 var kc51Data=new Array(response.data.archivePersonMedicalTreatmentLst.length);
  		 for(var i=0;i<response.data.archivePersonMedicalTreatmentLst.length;i++){
  			kc51Data[i]=new Ext.data.Record({});
            kc51Data[i].data.akc021=response.data.archivePersonMedicalTreatmentLst[i].akc021;//医疗人员类别 
            kc51Data[i].data.aae030=response.data.archivePersonMedicalTreatmentLst[i].aae030;//开始日期
            kc51Data[i].data.aae031=response.data.archivePersonMedicalTreatmentLst[i].aae031;//终止日期
            kc51Data[i].data.aae100=response.data.archivePersonMedicalTreatmentLst[i].aae100;//当前有效标志
            kc51Data[i].data.aae011=response.data.archivePersonMedicalTreatmentLst[i].aae011;//经办人 
            kc51Data[i].data.aae036=odin.Ajax.formatDateTime(response.data.archivePersonMedicalTreatmentLst[i].aae036);//经办时间
   	 			
  		 }
  		 kc51Store.removeAll();
  		 kc51Store.add(kc51Data);      	
      }
      ///////////////////////回调失败/////////////////////////////////
      function failfun(response){
      	 odin.showErrorMessage(response);
      	 return false;
      }
      ///////////////////////时间控制////////////////////////////////
      function changeAae036beg(obj){
      	var aae036beg=document.all.aae036beg.value;
      	document.all.aae001.value="";
      	if(aae036beg!=""&&controlDate(obj,aae036beg.length)==false){
      		document.all.aae036beg.value="";
      		return false;
      	}  	
      }	
      ///////////////////////时间控制////////////////////////////////
      function changeAae036end(obj){
      	document.all.aae001.value="";
      	var aae036end=document.all.aae036end.value;
      	if(aae036end!=""&&controlDate(obj,aae036end.length)==false){
      		document.all.aae036end.value="";
      		return false;
      	}  	
      }	
      ////////////////////tab 触发/////////////////////////
      function beforeTabChange(tabPanel,newTab,currentTab){
	    if(newTab.getId()=="medical_tab2"){
	        if(aac001_old!=aac001){
	            getMedicalAccountInfos();
	        }
	    } 
	    if(newTab.getId()=="medical_tab3"){
	        getMedicaltreatment();
	    }  	     
      } 
     ///////////////////////查询//////////////////////////
     function query(){
    	getMedicalAccountInfos();
     }
     function compute(){}
     function save(){}
     function clear(){}   
     
     function billPrintData(){
	 	var aae036beg=document.all.aae036beg.value;
	 	if(aae036beg==""){
	 		aae036beg="*";
	 	}
	 	var aae001=document.all.aae001.value;
	 	if(aae001==""){
	 		aae140="*";
	 	}
	 	var aae036end=document.all.aae036end.value;
	 	if(aae036end==""){
	 		aae036end="*";
	 	}
	 	var insure="";
	 	if(tab=="tab6"){
          	insure="('20','21','22','23')";
        }else{
        	insure="('25','26')";
        }
        //alert("升级开发中。。。。。");
	 	odin.billPrint("YW01030004",""," ND "+aae001+" aac001 "+aac001+" aae036beg "+aae036beg+" aae036end "+aae036end+" INSURE "+insure,true);     	
     }  
     function expExcelData(){
     	expExcel("ac59");
     }   

