/**
 * 人员综合查询
 * @author 周兆巍
 */	
		
	/////////////////////获取人员的综合信息///////////////////////////
	var aac001_old;
	var aac001;
	var tab3Clicked=false,tab5Clicked=false,tab6Clicked=false,tab6_2Clicked=false;
	function getPersonnelPropertys(response){	
	  odin.formClear(document.clearForm);  
	  gridClear();
	  aac001=response.aac001;
	  if(aac001_old==null||aac001_old==""){
	  	 aac001_old=aac001;
	  }
	  if(aac001_old!=aac001){
	  	tab3Clicked=false;
	  	tab5Clicked=false;
	  	tab6Clicked=false;
	  	tab6_2Clicked=false;
	  }
	  var eac001=response.eac001; 
      if(aac001!=""&&eac001!=""){
         getPersonnelProperty(aac001,getPersonnelPropertySuccess,null);      
         getPersonnelBasicInfo(eac001,getPersonnelBasicInfoSuccess,null);        
         getPersonnelInsuranceInfo(aac001,"","currentInsure",getPersonnelInsuranceInfoSuccess,null);                 
      }
	}
	function getPersonnelPropertySuccess(response){ 
		odin.setSelectValue("aac019",response.data.aac019);//特殊工种
	    odin.setSelectValue("eac076",response.data.eac076);//特殊人员类别
		document.all.eac065.value=response.data.eac065;//特殊工种月数
		odin.setSelectValue("aac013",response.data.aac013);//用工性质 
		odin.setSelectValue("aaa152",response.data.aaa152);//军转级别
		document.all.aac022.value=response.data.aac022; //军龄
		odin.setSelectValue("aaa154",response.data.aaa154);//荣誉级别
		document.all.aaa054.value=response.data.aaa054;//荣誉时间
		odin.setSelectValue("eac075",response.data.eac075);//公务员标记
		odin.setSelectValue("eac078",response.data.eac078); //建国前老工人 	
		odin.setSelectValue("eac077",response.data.eac077); //二乙	
		odin.setSelectValue("aaa179",response.data.aaa179); //从业状态	
		//odin.setSelectValue("akc021",response.data.akc021);//医疗人员类别
		//odin.setSelectValue("akc021country",response.data.akc021);//医疗人员类别
        document.all.eac114.value=response.data.eac114;//照片编码
        odin.setSelectValue("eac113",response.data.eac113);//自谋职业者标志
        document.all.eac101.value=response.data.eac101;//手机号码
	}	
	function getPersonnelBasicInfoSuccess(response){
	    odin.setSelectValue("aac012",response.data.aac012);//个人身份 
        odin.setSelectValue("aac020",response.data.aac020);//行政职务
        document.all.aac010.value=response.data.aac010;//户口所在地 
        odin.setSelectValue("aac011",response.data.aac011);//文化程度
        odin.setSelectValue("aac014",response.data.aac014);//专业技术职务
        odin.setSelectValue("aac015",response.data.aac015);//工人技术等级 
        document.all.aae005.value=response.data.aae005;//联系电话           
        document.all.aae006.value=response.data.aae006;//联系地址
        document.all.aae013.value=response.data.aae013;//备注
        if(response.data.aic162!=null){
           document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);//离退休日期
        }
	}
	function getPersonnelInsuranceInfoSuccess(response){
		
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
  			ab02Data[i].data.aae041=response.data[i].aae041;
  			ab02Data[i].data.aae042=response.data[i].aae042;			
  			ab02Data[i].data.aae180=response.data[i].aae180;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  		    ab02Data[i].data.eac070=response.data[i].eac070;
  			ab02Data[i].data.aac008=response.data[i].aac008;
  			ab02Data[i].data.aac031=response.data[i].aac031;
  			ab02Data[i].data.aae200=response.data[i].aae200;
  			ab02Data[i].data.aae003=response.data[i].aae003;
  			ab02Data[i].data.aae044=response.data[i].aae044;
  			if(response.data[i].eac114!=null&&response.data[i].eac114!=""){
  			   ab02Data[i].data.eac114=odin.Ajax.formatDateTime(response.data[i].eac114);
  			}else{
  			   ab02Data[i].data.eac114="0";
  			}  			
  			if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
  			   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
  			}else{
  			   ab02Data[i].data.aae036="0";
  			}
  			ab02Data[i].data.aae031=response.data[i].aae031;
  			ab02Data[i].data.aac013=response.data[i].aac013;
  			ab02Data[i].data.eac066=response.data[i].eac066;
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  	
	}

    function save(){}
    function clear(){}
	////////////////////根据输入条件获取人员应缴明细////////////////
	function getInsureCollectInfos(){
	     var aae140=document.all.aae140s.value;
	     if(document.all.aae140s_combo.value=="请您选择..."){
	        aae140="";
	     }
	     var aae003beg=document.all.aae003beg.value;
	     var aae003end=document.all.aae003end.value;
	     var aae078=document.all.aae078.value;
	     getInsureCollectInfo(aac001,aae140,aae003beg,aae003end,aae078,getInsureCollectInfoSuccess,null);
	}
	function getInsureCollectInfoSuccess(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;	
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aae180=response.data.ac43Lst[i].aae180;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[i].data.aae044=response.data.ac43Lst[i].aae044;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;	
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[i].data.aae079=response.data.ac43Lst[i].aae079;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);  	
	}
	///////////界面加载时调用修改日期格式并赋值///////////
     function renderDate(dateVal){
      if(!dateVal||dateVal==""){
       dateVal = new Date();
       }
       return odin.ext.util.Format.date(dateVal,'Y-m-d');
     }

    ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function beforeTabChange(tabPanel,newTab,currentTab){
 
        if(newTab.getId()=="tab3"){//缴费信息栏查询险种
            tab="tab3";
            if(aac001_old!=aac001){
	            odin.setSelectValue("aae140s","");
	            document.all.aae003beg.value="";
	            document.all.aae003end.value="";
	            odin.setSelectValue("aae078","");
	            var grid3Store=Ext.getCmp("grid3").store;
	            grid3Store.removeAll();            	
            }
            if(aac001!=null&&aac001!=""&&tab3Clicked==false){
                getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null);
                tab3Clicked=true;
                aac001_old=aac001;
            }
        }   
        if(newTab.getId()=="tab5"){//养老账户
            tab="tab5";
            if(aac001_old!=aac001){
	            var grid4Store=Ext.getCmp("grid4").store;
	            var grid5Store=Ext.getCmp("grid5").store;
	            grid4Store.removeAll();
	            grid5Store.removeAll();
            }
            if(aac001!=null&&aac001!=""&&tab5Clicked==false){
                getOldAgeAccountInfo(aac001,getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
                tab5Clicked=true;
                aac001_old=aac001;
            }
        }  
        if(newTab.getId()=="tab6"){//医保账户
            tab="tab6";
            if(aac001_old!=aac001){
	            odin.setSelectValue("aae140city","");//险种编码
	  		    document.all.akc087.value="";//历年帐户结余金额
	  		    document.all.ekc001.value="";//当前帐户结余金额
	  		    document.all.medicalMoney.value="";	  	
	  		    document.all.eac005.value="";//累计计息积数 
	  		    odin.setSelectValue("aae100","");//当前有效标志
	  		    odin.setSelectValue("eac054","");//医保卡状态
            }
            if(aac001!=null&&aac001!=""&&tab6Clicked==false){
            	getReceiveCardInfo(aac001,getReceiveCardInfoSuccess,null,true,true);
            	getMedicalInsureKeyAndValue(aac001,"city",getMedicalInsureKeyAndValueSuccess,null,true,true);
                iframe.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"&&tab="+tab;
                tab6Clicked=true;
                aac001_old=aac001;
            }
        }                      
        if(newTab.getId()=="tab6_2"){//农保账户
            tab="tab6_2";
            if(aac001_old!=aac001){
	            odin.setSelectValue("aae140country","");//险种编码
	  		    document.all.akc087country.value="";//历年帐户结余金额
	  		    document.all.ekc001country.value="";//当前帐户结余金额
	  		    document.all.medicalMoneycountry.value="";	  	
	  		    document.all.eac005country.value="";//累计计息积数 
	  		    odin.setSelectValue("aae100country","");//当前有效标志
	  		    odin.setSelectValue("eac054country","");//医保卡状态
            }
            if(aac001!=null&&aac001!=""&&tab6_2Clicked==false){
            	getMedicalInsureKeyAndValue(aac001,"country",getMedicalInsureKeyAndValueSuccess2,null,true,true);
                iframe2.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"&&tab="+tab;
                tab6_2Clicked=true;
                aac001_old=aac001;
            }
        }        
                              
	}
	 //////////////////获取城保险种//////////////////////////////
	 function getMedicalInsureKeyAndValueSuccess(response){
       odin.reSetSelectData('aae140city',response.data);
	   var aae140city=document.all.aae140city.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window." + aae140city + "_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window."+aae140city+"_select")){
            sel_data  = eval(aae140city+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == aae140city){
                    grid.store.getAt(row).set(aae140city,sel_data[i][0]);
                }
            }
       } 
       getMedicalAccountInfo(aac001,response.data[0].key,getMedicalAccountInfoSuccess,getMedicalAccountInfoFail); 
       getMedicalAccountByAccountState(aac001,"city",getMedicalAccountCitySuccess,null,true,true);	 	
	 }
	 
	//////////////////查询人员医保账户信息/////////////////////////
	function  getMedicalAccountInfoSuccess(response){
  		//人员医保账户信息
  		odin.setSelectValue("aae140city",response.data.medicalPara.aae140);//险种编码
  		document.all.akc087.value=response.data.medicalPara.akc087;//历年帐户结余金额
  		document.all.ekc001.value=response.data.medicalPara.ekc001;//当前帐户结余金额
  		document.all.medicalMoney.value=response.data.medicalPara.medicalMoney;
  		document.all.eac005.value=response.data.medicalPara.eac005;//累计计息积数 
  		odin.setSelectValue("aae100",response.data.medicalPara.aae100);//当前有效标志
  		odin.setSelectValue("eac054",response.data.medicalPara.eac054);//医保卡状态	
  		odin.setSelectValue("eac054country",response.data.medicalPara.eac054);//医保卡状态		
	}
	//////////////////查询人员医保账户信息/////////////////////////
	function getMedicalAccountInfoSuccess2(response){
  		odin.setSelectValue("aae140country",response.data.medicalPara.aae140);//险种编码
  		document.all.akc087country.value=response.data.medicalPara.akc087;//历年帐户结余金额
  		document.all.ekc001country.value=response.data.medicalPara.ekc001;//当前帐户结余金额
  		document.all.medicalMoneycountry.value=response.data.medicalPara.medicalMoney;
  		document.all.eac005country.value=response.data.medicalPara.eac005;//累计计息积数 
  		odin.setSelectValue("aae100country",response.data.medicalPara.aae100);//当前有效标志
  		odin.setSelectValue("eac054country",response.data.medicalPara.eac054);//医保卡状态			
	}
	
	 ////////////////////查询农保信息//////////////////////////////
	 function getArchivePersonMedicalBaseSuccess(response){
  		var gri10Store=Ext.getCmp("grid10").store;
  		var gri10Data=new Array();
  		for(var i=0;i<response.data.archivePersonMedicalBaseParaLst.length;i++){
  			gri10Data[i]=new Ext.data.Record({});
  			gri10Data[i].data.aae001=response.data.archivePersonMedicalBaseParaLst[i].aae001;//年度
  			gri10Data[i].data.aac003=response.data.archivePersonMedicalBaseParaLst[i].aac003;//姓名
  			gri10Data[i].data.eaz088=response.data.archivePersonMedicalBaseParaLst[i].eaz088;//户号
  			gri10Data[i].data.eaz079=response.data.archivePersonMedicalBaseParaLst[i].eaz079;//户别
  			gri10Data[i].data.eab009=response.data.archivePersonMedicalBaseParaLst[i].eab009;//街道
  			gri10Data[i].data.aaa156=response.data.archivePersonMedicalBaseParaLst[i].aaa156;//与户主关系
  			gri10Data[i].data.eaz076=response.data.archivePersonMedicalBaseParaLst[i].eaz076;//街村委会(村编码)
  			gri10Data[i].data.eaz077=response.data.archivePersonMedicalBaseParaLst[i].eaz077;//街路巷
  		}	
  		gri10Store.removeAll();
  		gri10Store.add(gri10Data);   
	
  		var gri11Store=Ext.getCmp("grid11").store;
  		var gri11Data=new Array();
  		for(var i=0;i<response.data.archivePersonYearMedicalBaseParaLst.length;i++){
  			gri11Data[i]=new Ext.data.Record({});
  			gri11Data[i].data.aae001=response.data.archivePersonYearMedicalBaseParaLst[i].aae001;//参保年度
  			gri11Data[i].data.aae140=response.data.archivePersonYearMedicalBaseParaLst[i].aae140;//险种编码
  			gri11Data[i].data.eac094=response.data.archivePersonYearMedicalBaseParaLst[i].eac094;//参加征地标记
  			gri11Data[i].data.eac048=response.data.archivePersonYearMedicalBaseParaLst[i].eac048;//低保标记
  			gri11Data[i].data.eac095=response.data.archivePersonYearMedicalBaseParaLst[i].eac095;//独生子女标记
  			gri11Data[i].data.eac096=response.data.archivePersonYearMedicalBaseParaLst[i].eac096;//在乡复原军人标记
  			gri11Data[i].data.eac097=response.data.archivePersonYearMedicalBaseParaLst[i].eac097;//民办退休教师标记
  			gri11Data[i].data.eac098=response.data.archivePersonYearMedicalBaseParaLst[i].eac098;//农村劳动模范标记
  			gri11Data[i].data.eaz080=response.data.archivePersonYearMedicalBaseParaLst[i].eaz080;//缴费标记
  			gri11Data[i].data.eac114=response.data.archivePersonYearMedicalBaseParaLst[i].eac114;//业务分类

  		}	
  		gri11Store.removeAll();
  		gri11Store.add(gri11Data);  	  		 	
	 }
     
     function  getMedicalBlackListFail(response){
        odin.showErrorMessage(response);
     }
     
     ///////////////////获取医保年度参数回调成功//////////////////////////	 
     function getMedicalYearParaSuccess(response){
     	//document.all.eke054.value=response.data;
     }
     ///////////////////获取医保年度参数回调失败//////////////////////////	 
     function getMedicalYearParaFail(response){
     	odin.showErrorMessage(response);
     }   
     //////////////////盘片导出//////////////////////////////// 
     function expExcelData(){
		expExcel("grid3");
	 } 
	 function compute(){} 
	 function query(){}
	 function billPrintData(){
	 	var aae003beg=document.all.aae003beg.value;
	 	if(aae003beg==""){
	 		aae003beg="*";
	 	}
	 	var aae140=document.all.aae140s.value;
	 	if(aae140==""){
	 		aae140="*";
	 	}
	 	var aae003end=document.all.aae003end.value;
	 	if(aae003end==""){
	 		aae003end="*";
	 	}
	 	var aae078=document.all.aae078.value;
	 	if(aae078==""){
	 		aae078="*";
	 	}
	 	odin.billPrint("YW01030002",""," aac001 "+aac001+" aae140 "+aae140+" aae003beg "+aae003beg+" aae003end "+aae003end+" aae078 "+aae078,true);
	 }

	 //////////////////获取农保险种//////////////////////////////
	 function getMedicalInsureKeyAndValueSuccess2(response){
       odin.reSetSelectData('aae140country',response.data);	
	   var aae140country=document.all.aae140country.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window.aae140_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window.aae140_select")){
            sel_data  = eval("aae140_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == aae140country){
                    grid.store.getAt(row).set("aae140country",sel_data[i][0]);
                }
            }
       } 
       if(response.data.length>0){
       	   getMedicalAccountByAccountState(aac001,"country",getMedicalAccountCountrySuccess,null,true,true);	 	 
       }
	 }
	 function getMedicalAccountCitySuccess(response){
	 	document.getElementById("citymoney").innerText=response.data; 
	 }
	 
	 function getCountryMedicalInsure(){
	 	var aae140country=document.all.aae140country.value; 
	    getMedicalAccountInfo(aac001,aae140country,getMedicalAccountInfoSuccess2,getMedicalAccountInfoFail);	 	
	 }

	 function getMedicalAccountCountrySuccess(response){
	 	document.getElementById("countrymoney").innerText=response.data; 
	 }
	
    ////////////////////当前参保缴费情况////////////////////  
	function changeCurrentInsure(){
        var currentInsure=document.all.currentInsure.checked;
        if(currentInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=true;
        	document.all.allInsure.checked=false;
        }  
        getPersonnelInsuranceInfo(aac001,"","currentInsure",getPersonnelInsuranceInfoSuccess,null);		
	}
	///////////////////////退休险种情况//////////////////////
	function changeRetireInsure(){
        var retireInsure=document.all.retireInsure.checked;
        if(retireInsure==true){
        	document.all.retireInsure.checked=true;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPersonnelInsuranceInfo(aac001,"('1','2')","retireInsure",getPersonnelInsuranceInfoSuccess,null);		
	}
	////////////////////当前参保险种的历史变动信息////////////////////////////////
	function changeCurrentAndHistoryInsure(){
        var currentAndHistoryInsure=document.all.currentAndHistoryInsure.checked;
        if(currentAndHistoryInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=true;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPersonnelInsuranceInfo(aac001,"","currentAndHistoryInsure",getPersonnelInsuranceInfoSuccess,null);				
	}
	//////////////////////////全部//////////////////////////////////// 
	function changeAllInsure(){
		var allInsure=document.all.allInsure.checked;
        if(allInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=true;
        }  
        getPersonnelInsuranceInfo(aac001,"","allInsure",getPersonnelInsuranceInfoSuccess,null);			
	} 
	
	function getAae140KeyAndValueSuccess(response){
       odin.reSetSelectData('aae140s',response.data);	
	   var aae140=document.all.aae140s.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window." + aae140 + "_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window."+aae140+"_select")){
            sel_data  = eval(aae140+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(aae140,sel_data[i][0]);
                }
            }
       }                 
	}
	
	//////////////////////////gird的清空/////////////////////////////////÷
	function gridClear(){			
        var grid3Store=Ext.getCmp("grid3").store;
        grid3Store.removeAll();                            	        	       	        		
	}
	
	//////////////////获取农保险种//////////////////////////////
	 function getMedicalInsureKeyAndValueSuccess2(response){
       odin.reSetSelectData('aae140country',response.data);	
	   var aae140country=document.all.aae140country.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window.aae140_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window.aae140_select")){
            sel_data  = eval("aae140_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == aae140country){
                    grid.store.getAt(row).set("aae140country",sel_data[i][0]);
                }
            }
       } 
       if(response.data.length>0){
       	   getMedicalAccountInfo(aac001,response.data[0].key,getMedicalAccountInfoSuccess2,getMedicalAccountInfoFail); 
       	   getMedicalAccountByAccountState(aac001,"country",getMedicalAccountCountrySuccess,null,true,true);	 	 
       }
	   function  getMedicalAccountInfoFail(response){
		    odin.showErrorMessage(response);
	   }  
	   function getMedicalAccountCountrySuccess(response){
	    	document.getElementById("countrymoney").innerText=response.data; 
	   }	    
	 }

	///////////////////人员养老年度账户和人员养老实时账户/////////////////////////
	function  getOldAgeAccountInfoSuccess(response){
 		//人员养老年度账户
  		var oldageYearStore=Ext.getCmp("grid4").store;
  		var oldageYearData=new Array();
  		for(var i=0;i<response.data.ic02Lst.length;i++){
  			oldageYearData[i]=new Ext.data.Record({});		
            oldageYearData[i].data.aaa119=response.data.ic02Lst[i].aaa119;	
  			oldageYearData[i].data.aae001=response.data.ic02Lst[i].aae001;  						
  			oldageYearData[i].data.lastYearMoney=response.data.ic02Lst[i].lastyearmoney;//上年末累计储存额
  			oldageYearData[i].data.lastYearPersonMoney=response.data.ic02Lst[i].lastyearpersonmoney;//上年末累计储存额个人部分
  			oldageYearData[i].data.lastYearAccrual=response.data.ic02Lst[i].lastyearaccrual;//上年末累计储存额利息
  			oldageYearData[i].data.lastYearPersonAccrual=response.data.ic02Lst[i].lastyearpersonaccrual;//上年末累计储存额利息个人部分			
  			oldageYearData[i].data.payBase=response.data.ic02Lst[i].paybase;//本年缴费基数
  			oldageYearData[i].data.payMonths=response.data.ic02Lst[i].paymonths;//本年缴费月数			
  			oldageYearData[i].data.thisYearMoney=response.data.ic02Lst[i].thisyearmoney;//本年累计储存额
  			oldageYearData[i].data.thisYearPersonMoney=response.data.ic02Lst[i].thisyearpersonmoney;//本年末累计储存额个人部分			
            oldageYearData[i].data.thisYearAccrual=response.data.ic02Lst[i].thisyearaccrual;//本年末累计储存额利息 
            oldageYearData[i].data.thisYearPersonAccrual=response.data.ic02Lst[i].thisyearpersonaccrual;//本年末累计储存额利息个人部分 
            oldageYearData[i].data.laterYearMoney=response.data.ic02Lst[i].lateryearmoney;//年末累计储存额
  			oldageYearData[i].data.laterYearPersonMoney=response.data.ic02Lst[i].lateryearpersonmoney;//年末累计储存额个人部分			                 	 					
  			oldageYearData[i].data.eia001=response.data.ic02Lst[i].eia001;
  			oldageYearData[i].data.eac038=response.data.ic02Lst[i].eac038;
  			oldageYearData[i].data.eic209=response.data.ic02Lst[i].eic209;
  			oldageYearData[i].data.eic208=response.data.ic02Lst[i].eic208;	
  		} 
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);

  		//人员养老实时账户
  		var oldageRealtimeStore=Ext.getCmp("grid5").store;
  		var oldageRealtimeData=new Array(); 
  		for(var i=0;i<response.data.ic50Lst.length;i++){
  			oldageRealtimeData[i]=new Ext.data.Record({});
            oldageRealtimeData[i].data.aae240=response.data.ic50Lst[i].aae240;	
  			oldageRealtimeData[i].data.eac047=response.data.ic50Lst[i].eac047; 			
  			oldageRealtimeData[i].data.aae238=response.data.ic50Lst[i].aae238;
  			oldageRealtimeData[i].data.aae100=response.data.ic50Lst[i].aae100;
  			oldageRealtimeData[i].data.aae206=response.data.ic50Lst[i].aae206;
  			oldageRealtimeData[i].data.aae237=response.data.ic50Lst[i].aae237;
  		}  
  		oldageRealtimeStore.removeAll();
  		oldageRealtimeStore.add(oldageRealtimeData);		
	}
	function  getOldAgeAccountInfoFail(response){
	    odin.showErrorMessage(response);
	}
    ///////////////////获取领卡信息////////////////////////////////////
    function getReceiveCardInfoSuccess(response){
    	
    	document.getElementById("societystate").innerText=response.data.eac054; 
    	document.getElementById("societycard").innerText=response.data.eac051; 
    	document.getElementById("receiveperson").innerText=response.data.eaz044; 
    	document.getElementById("receivetime").innerText=response.data.receivetime; 
    }	
	function  getMedicalAccountInfoFail(response){
	    odin.showErrorMessage(response);
	}

