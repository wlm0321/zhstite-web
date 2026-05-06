/**
 * 人员综合查询
 * @author 周兆巍
 */	
		
	/////////////////////获取人员的综合信息///////////////////////////
	var aac001_old;
	var aac001;
	var tab2Clicked=false,tab3Clicked=false,tab4Clicked=false,tab5Clicked=false,tab6Clicked=false,tab6_2Clicked=false,tab7Clicked=false,tab8Clicked=false,tab9Clicked=false;
	function getPersonnelPropertys(response){	
	  odin.formClear(document.clearForm);  
	  aac001=response.aac001;
	  if(aac001_old==null||aac001_old==""){
	  	 aac001_old=aac001;
	  }
	  if(aac001_old!=aac001){
	  	tab2Clicked=false;
	  	tab3Clicked=false;
	  	tab4Clicked=false;
	  	tab5Clicked=false;
	  	tab6Clicked=false;
	  	tab6_2Clicked=false;
	  	tab7Clicked=false;
	  	tab8Clicked=false;
	  	tab9Clicked=false;
	  }
	  var eac001=response.eac001; 
      if(aac001!=""&&eac001!=""){
         getPersonnelProperty(aac001,getPersonnelPropertySuccess,null);      
         getPersonnelBasicInfo(aac001,getPersonnelBasicInfoSuccess,null);        
      }
	}
	
	
function getPersonnelPropertySuccess(response){ 
	odin.setSelectValue('akc021_str',response.data.akc021);
	odin.setSelectValue('aaa154',response.data.aaa154);
 
		
	odin.setSelectValue('eac145',response.data.eac145) ;
  	odin.setSelectValue('eac125',response.data.eac125) ;
  	odin.setSelectValue('eac146',response.data.eac146) ;
  	odin.setSelectValue('eac147',response.data.eac147) ;
  	odin.setSelectValue('eac148',response.data.eac148) ;
  	odin.setSelectValue('aac019',response.data.aac019) ;
  	document.all.eac065.value=response.data.eac065;
	odin.setSelectValue('aaa152',response.data.aaa152) ;
	document.all.aac022.value=response.data.aac022;
	odin.setSelectValue('eac144',response.data.eac144) ;
	odin.setSelectValue('eac075',response.data.eac075) ;
	odin.setSelectValue('eac089',response.data.eac089) ;
	odin.setSelectValue('eac077',response.data.eac077) ;
	odin.setSelectValue('eac078',response.data.eac078) ;
	odin.setSelectValue('aac085',response.data.aac085);
	odin.setSelectValue('eac200',response.data.eac200);
odin.setSelectValue('eac122',response.data.eac122);
		var time11=response.data.aac054.toString();
		if(time11!=''&&time11!=null){
			document.all.aac054_str.value=time11.substring(0,4)+"-"+time11.substring(4,6);
		}else{
			document.all.aac054_str.value="";
		}
		
		document.all.eac151.value=response.data.eac151;
}
	
	function getPersonnelBasicInfoSuccess(response){
	  document.all.aae135.value=response.data.aae135;
			document.all.aac003.value=response.data.aac003;
			odin.setSelectValue('aaa029',response.data.aaa029);
			odin.setSelectValue('aac004',response.data.aac004);
			
			//出生日期
			var date0=response.data.aac006;
			var date1=Date.parseDate(date0,'Ymd');
			var birthdata=date1.format('Y-m-d');
	 		if(birthdata==""){
		   		document.all.aac006_str.value="";
			}else{
				document.all.aac006_str.value=birthdata;
			}
			odin.setSelectValue('aac005',response.data.aac005);
			odin.setSelectValue('aac009',response.data.aac009);
			document.all.aac010.value=response.data.aac010;
			odin.setSelectValue('aac011',response.data.aac011);
			
			//参加工作日期
			var date3=response.data.aac007;
			var date2=Date.parseDate(date3,'Ymd');
			var workdata=date2.format('Y-m-d');
			if(workdata==""){
	   			document.all.aac007_str.value="";
	 		}else{
	   		    document.all.aac007_str.value=workdata;
	 		}
	 		
	 		odin.setSelectValue('aab301',response.data.aab301);
	 		odin.setSelectValue('aac012',response.data.aac012);
	 		odin.setSelectValue('eab009',response.data.eab009);
	 		odin.setSelectValue('eab030',response.data.eab030);
	 		odin.setSelectValue('aae147',response.data.aae147);
	 		odin.setSelectValue('aac014',response.data.aac014);
	 		odin.setSelectValue('aac015',response.data.aac015);
	 		odin.setSelectValue('aac020',response.data.aac020);
	 		odin.setSelectValue('aac017',response.data.aac017);
	 		odin.setSelectValue('eac068',response.data.eac068);
	 		document.all.aab401.value=response.data.aab401;
	 		var aae005=response.data.aae005;
	 		document.all.aae005_1.value=aae005.toString().substring(0,4);
	 		document.all.aae005_2.value=aae005.toString().substring(4,13);
	 		document.all.eac101.value=response.data.eac101;
	 		document.all.aae007.value=response.data.aae007;
	 		document.all.aae159.value=response.data.aae159;
	 		document.all.aae006.value=response.data.aae006;
	 		document.all.aae013.value=response.data.aae013; 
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
    ///////////////////////查询//////////////////////////
    function query(){
    	if(tab=="tab7"){
    		getMedicalAccountInfoByCondition();
    	}else{
    	    getInsureCollectInfos();
    	}
    }
    function save(){}
    function clear(){}
    
    var aac008='1';
	function changeQueryTerminate(){
        var flag=document.all.terminate.checked;
        if(flag==true){
           aac008='4';
        }else{
           aac008='1';
        }	
	}
	////////////////////根据输入条件获取人员应缴明细////////////////
	function getInsureCollectInfos(){
		 var aae017=document.all.aae017.value;
	     var aae140=document.all.aae140s.value;
	     if(document.all.aae140s_combo.value=="请您选择..."){
	     	odin.alert('请选择险种查询');
	        return false;
	     }
	     if(aae140==""){
	     	odin.alert('请选择险种查询');
	        return false;
	     }
	     var aae003beg=document.all.aae003beg.value;
	     var aae003end=document.all.aae003end.value;
	     var aae078=document.all.aae078.value;
	     if(aac001==null||aac001==''||aac001==0){
	     	odin.alert('请输入人员信息');
	     	return false;
	     }
	     getInsureCollectInfo(aac001,aae140,aae003beg,aae003end,aae078,aac008,aae017,getInsureCollectInfoSuccess,null);
	}
	
	function getInsureCollectInfosno(){
		 var aae140=document.all.aae140ss.value;
	     if(document.all.aae140ss_combo.value=="请您选择..."　||　aae140==''||aae140==null){
	     	odin.alert("请先选择险种！");
	     	return ;
	        //aae140="";
	     }
	     var aae003beg=document.all.aae003beg_1.value;
	     var aae003end=document.all.aae003end_1.value;
	     if(aac001==null||aac001==''||aac001==0){
	     	odin.alert('请输入人员信息');
	     	return false;
	     }
	     getInsureCollectInfonos(aac001,aae140,aae003beg,aae003end,getInsureCollectInfonoSuccess,null);
	}
	
function getInsureCollectInfonoSuccess(response){
	if(response.data.ac43Lst==null||response.data.ac43Lst=="null"){
			var accountStore=Ext.getCmp("grid20").store;
			 accountStore.removeAll(); 
	}else{
  		var collectStore=Ext.getCmp("grid20").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].aae003.toString().substring(0,4);
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;
            collectData[i].data.aaz223=response.data.ac43Lst[i].aaz223;	
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;	
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aae017=response.data.ac43Lst[i].aae017;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;	
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[i].data.aae079=response.data.ac43Lst[i].aae079;
       
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);  
	}	
}
	
	function getInsureCollectInfoSuccess(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		var bzdzh = document.all.bzdzh.value;
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;
            collectData[i].data.aaz223=response.data.ac43Lst[i].aaz223;	
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;	
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aae017=response.data.ac43Lst[i].aae017;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;	
            collectData[i].data.aaa121=response.data.ac43Lst[i].aaa121;	
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[i].data.aaz289=response.data.ac43Lst[i].aaz289;
            collectData[i].data.aae079=response.data.ac43Lst[i].aae079;
            var dss=parseFloat(response.data.ac43Lst[i].aae021)+parseFloat(response.data.ac43Lst[i].aae023)+parseFloat(response.data.ac43Lst[i].aae025)+parseFloat(response.data.ac43Lst[i].aae027)+parseFloat(response.data.ac43Lst[i].aae029);
       		collectData[i].data.grje=(Math.round(dss*100))/100;
       		if(response.data.ac43Lst[i].aae140=="13"){
       			 var bzdzhje= parseFloat(response.data.ac43Lst[i].aae058)*parseFloat(bzdzh);
       			 collectData[i].data.bzdje=(Math.round(bzdzhje*100))/100;
       		}else{
       			collectData[i].data.bzdje =0;
       		}
       		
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
	
	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aaz002=record.data.aaz002;
       var changeFlag=record.data.changeFlag;
       var archiveFlag=record.data.archiveFlag;
       var propertyFlag=record.data.propertyFlag;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aaz002+","+changeFlag+","+archiveFlag+","+propertyFlag+");'>"+value+"</a>";
	   }   
	}

	////////////////////打开变动信息////////////////////
	function openWindow(sno,changeFlag,archiveFlag,propertyFlag){
		if(sno!=null&&sno!=""&&changeFlag==true&&archiveFlag==false&&propertyFlag==false){
			var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivequery/archivequery_insurechange.jsp?aaz002="+sno+"&changeFlag="+changeFlag+"&archiveFlag="+archiveFlag+"&propertyFlag="+propertyFlag,null,"help:no;status:no;dialogWidth:32;dialogHeight:24");
		}
		if(sno!=null&&sno!=""&&changeFlag==false){
			var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivequery/archivequery_archivechange.jsp?aaz002="+sno+"&changeFlag="+changeFlag+"&archiveFlag="+archiveFlag+"&propertyFlag="+propertyFlag,null,"help:no;status:no;dialogWidth:32;dialogHeight:24");
		}							
    }	
    
    ////////////////////根据条件查询人员报销明细///////////////////////////
    function getMedicalAccountInfoByCondition(){
        if(aac001!=null&&aac001!=""){
            var eke054=document.all.eke054.value;
            var ake010beg=document.all.ake010beg.value;
            var ake010end=document.all.ake010end.value;
            var aka078=document.all.aka078.value;
            var aka030=document.all.aka030.value;
            var allAccount=document.all.allAccount.checked;
            var ctiyAccount=document.all.ctiyAccount.checked;
            var countryAccount=document.all.countryAccount.checked;
            var medicalAccountState="";
            if(document.all.aka078.value=="请您选择..."){
                 aka078="";
            }
            if(document.all.aka030.value=="请您选择..."){
                 aka030="";
            }    
            if(ctiyAccount==true){
            	medicalAccountState="city";
            } 
            if(countryAccount==true){
            	medicalAccountState="country";
            }          	            
            getMedicalDeskAccountInfo(aac001,eke054,ake010beg,ake010end,aka078,aka030,medicalAccountState,getMedicalDeskAccountInfoSuccess,getMedicalDeskAccountInfoFail);
        }    	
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
        if(newTab.getId()=="tab3"){//缴费信息栏查询险种
            tab="tab3";       
           	odin.setSelectValue('aae017',"0");
            getAaa005(getAaa005Success,null);
            function getAaa005Success(response){
            	document.all.bzdzh.value=response.data;
            }
            if(aac001_old!=aac001){
	            odin.setSelectValue("aae140s","");
	            document.all.aae003beg.value="";
	            document.all.aae003end.value="";
	            odin.setSelectValue("aae078","");
	            var grid3Store=Ext.getCmp("grid3").store;
	            //document.all.terminate.checked=false;
	            grid3Store.removeAll();            	
            }
            if(aac001!=null&&aac001!=""&&tab3Clicked==false){
                getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null);
                tab3Clicked=true;
                aac001_old=aac001;
            }
        }
        
        
          if(newTab.getId()=="tab4"){//医保明细
            tab="tab4";
        	if(aac001!=""&&aac001!=null){
        		getAccountSum(aac001,getAccountSumSuccess,getAccountSumFail,null,null);
        		iframe.location.href=contextPath+"/pages/medicalmgmt/medicalquery/medicalAccountQuery.jsp?aac001="+aac001+"";
        	}else{
        		iframe.location.href=contextPath+"/pages/medicalmgmt/medicalquery/medicalAccountQuery.jsp?";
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
            	    tab5Clicked=true;
                aac001_old=aac001;
            }
        }
                              
	}

	function getAccountSumSuccess(response){
		document.getElementById("citymoney").innerText = odin.round((response.data.sum),2);
	}
	function getAccountSumFail(){
		document.getElementById("citymoney").innerText = odin.round(0.00,2);
        	
		//alert("查询无记录！");
	}
	
	////////////////////根据输入条件获取人员应缴明细////////////////
	function getOldAgeInsureInfos(){
	     var aae140_old=document.all.aaa.value;
	     if(aae140_old==null){
	        aae140="";
	     }
	     if(aac001==null||aac001==''||aac001==0){
	     	odin.alert('请输入人员信息');
	     	return false;
	     }
        getOldAgeAccountInfo(aac001,aae140_old,getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
        getIca5Info(aac001,aae140_old,getIca5InfoSuccess,getOldAgeAccountInfoFail);     
	}
	
	
	function getIca5InfoSuccess(response){
		//人员养老年度账户
		if(response.data!=null){
			var oldageYearStore=Ext.getCmp("grid5").store;
	  		var oldageYearData=new Array();
	  		for(var i=0;i<response.data.length;i++){
	  			oldageYearData[i]=new Ext.data.Record({});		
	            oldageYearData[i].data.aae001=response.data[i].aae001;	
	            oldageYearData[i].data.aab001=response.data[i].aab001;	
	                  oldageYearData[i].data.aab004=response.data[i].aab004;	
	            oldageYearData[i].data.aae140=response.data[i].aae140;	
	            oldageYearData[i].data.aic080=response.data[i].aic080;	
	            oldageYearData[i].data.aic079=response.data[i].aic079;	
	            oldageYearData[i].data.aic020=response.data[i].aic020;	
	  		} 
	  		oldageYearStore.removeAll();
	  		oldageYearStore.add(oldageYearData);
		}
	}
	
	
	
	
	
	
	
	
	
    ///////////////////获取领卡信息////////////////////////////////////
    function getReceiveCardInfoSuccess(response){
    	
    	document.getElementById("societystate").innerText=response.data.eac054; 
    	document.getElementById("societycard").innerText=response.data.eac051; 
    	document.getElementById("receiveperson").innerText=response.data.eaz044; 
    	document.getElementById("receivetime").innerText=response.data.receivetime; 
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
  			oldageYearData[i].data.eac058=response.data.ic02Lst[i].eac058;
  		} 
  		oldageYearStore.removeAll();
  		oldageYearStore.add(oldageYearData);


	}
	function  getOldAgeAccountInfoFail(response){
	    odin.showErrorMessage(response);
	}
	
	
     
    
     
     function  getMedicalBlackListFail(response){
        odin.showErrorMessage(response);
     }
     ////////////////////人员变动信息/////////////////////////
  	 function getPersonArchiveQuerySuccess(response){
  		var personChangeStore=Ext.getCmp("grid2").store;
  		var personChangeData=new Array(response.data.personInsureChangeLst.length);
  		//alert(odin.encode(response.data.personInsureChangeLst));
  		for(var i=0;i<response.data.personInsureChangeLst.length;i++){
  			personChangeData[i]=new Ext.data.Record({});
  			personChangeData[i].data.aae284=response.data.personInsureChangeLst[i].aae284; 
  			personChangeData[i].data.aae014=response.data.personInsureChangeLst[i].aae014;
  			personChangeData[i].data.aaz002=response.data.personInsureChangeLst[i].aaz002;
  			personChangeData[i].data.aaa121=response.data.personInsureChangeLst[i].aaa121;
  			personChangeData[i].data.changeFlag=response.data.personInsureChangeLst[i].changeFlag;
  			personChangeData[i].data.archiveFlag=response.data.personInsureChangeLst[i].archiveFlag;
  			personChangeData[i].data.propertyFlag=response.data.personInsureChangeLst[i].propertyFlag;	
  			if(response.data.personInsureChangeLst[i].changeFlag==true){
  			    personChangeData[i].data.change="参保关系变更";
  			}
  			if(response.data.personInsureChangeLst[i].archiveFlag==true){
  			    personChangeData[i].data.change="基本信息变更";
  			}  
  			if(response.data.personInsureChangeLst[i].propertyFlag==true){
  				personChangeData[i].data.change="特殊属性变更";
  			}					
            personChangeData[i].data.aae002=response.data.personInsureChangeLst[i].aae002;					
  			personChangeData[i].data.aae217=odin.Ajax.formatDateTime(response.data.personInsureChangeLst[i].aae217);
  			personChangeData[i].data.aae218=odin.Ajax.formatDateTime(response.data.personInsureChangeLst[i].aae218);
  			personChangeData[i].data.aae011=response.data.personInsureChangeLst[i].aae011;		
  			personChangeData[i].data.opseno=response.data.personInsureChangeLst[i].opseno;
  		}  		
  		personChangeStore.removeAll();
  		personChangeStore.add(personChangeData);		
  			
	}  
     function  getPersonArchiveQueryFail(response){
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
	 
	 function getCityMedicalInsure(){
	 	var aae140city=document.all.aae140city.value; 
	    getMedicalAccountInfo(aac001,aae140city,getMedicalAccountInfoSuccess,getMedicalAccountInfoFail);
	 }
	 function getCountryMedicalInsure(){
	 	var aae140country=document.all.aae140country.value; 
	    getMedicalAccountInfo(aac001,aae140country,getMedicalAccountInfoSuccess2,getMedicalAccountInfoFail);	 	
	 }
	 
	 function getMedicalAccountCitySuccess(response){
	 	document.getElementById("citymoney").innerText=response.data; 
	 }
	 function getMedicalAccountCountrySuccess(response){
	 	document.getElementById("countrymoney").innerText=response.data; 
	 }
	 //////////////////修改查询报销险种//////////////////////////
	 function changeCheckBox1(){
        var allAccount=document.all.allAccount.checked;
        if(allAccount==true){
        	document.all.ctiyAccount.checked=false;
        	document.all.countryAccount.checked=false;
        	document.all.allAccount.checked=true;
        }        
	 }
	 function changeCheckBox2(){
        var ctiyAccount=document.all.ctiyAccount.checked;
        if(ctiyAccount==true){
        	document.all.allAccount.checked=false;
        	document.all.countryAccount.checked=false;
        	document.all.ctiyAccount.checked=true;
        }	
	 }
	 function changeCheckBox3(){
        var countryAccount=document.all.countryAccount.checked;	 
        if(countryAccount==true){
        	document.all.ctiyAccount.checked=false;
        	document.all.allAccount.checked=false;
        	document.all.countryAccount.checked=true;
        }       	
	 }
	 ///////////////改变grid 字体颜色 是：红色 否:黑色////////////////////
	 function changeColor2(value, params, record,rowIndex,colIndex,ds){
	    var grid=Ext.getCmp('grid11');
		var eac095=record.data.eac095;
		if (odin.cueSelectArrayData.length > 0) {
				eval("window.eac095_select = odin.cueSelectArrayData; ");
		}
		if(eval("window.eac095_select")){
		sel_data  = eval("eac095_select");
		for(i=0;i<sel_data.length;i++){
		    if(sel_data[i][0] == eac095){
		        grid.store.getAt(rowIndex).set("eac095",sel_data[i][1]);
		        }
		    }
	    }	 	
		if(eac095=='1'){ 
		  return "<font color=red>"+grid.store.getAt(rowIndex).get("eac095")+"</font>";
		}else{
		   	  return grid.store.getAt(rowIndex).get("eac095");
		}    	 	
	 }	
	 ////////////////////设置超链接///////////////////////////  
	 function changeToUrl2(value, params, record,rowIndex,colIndex,ds){
       var aaz216=record.data.aaz216;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow2("+aaz216+");'>"+value+"</a>";
	   }   
	}
	
	////////////////////打开变动信息////////////////////
	function openWindow2(aaz216){
		queryItem(aaz216,itemQuerySuccess,null);  
		
    }
    function itemQuerySuccess(response){
		var grid1Data = new Array(response.data.queryList_yp.length);
		for(var i=0;i<response.data.queryList_yp.length;i++){	
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
			grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
			grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
			grid1Data[i].data.ake005=(response.data.queryList_yp[i])[16];
			grid1Data[i].data.ake006=(response.data.queryList_yp[i])[17];
			grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
			grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
			grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
			grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
			grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
			grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
			grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
			grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
			grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
			grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
			grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
			grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
			grid1Data[i].data.kbje=odin.round((response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8],2);
			grid1Data[i].data.aka061=(response.data.queryList_yp[i])[15];
			grid1Data[i].data.ake007=(response.data.queryList_yp[i])[18];
		}
	
		var grid2Data = new Array(response.data.queryList_zl.length);
		for(var i=0;i<response.data.queryList_zl.length;i++){	
			grid2Data[i]=new Ext.data.Record({});
			grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
			grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
			grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
			grid2Data[i].data.ake005=(response.data.queryList_zl[i])[16];
			grid2Data[i].data.ake006=(response.data.queryList_zl[i])[17];
			grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
			grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
			grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
			grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
			grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
			grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
			grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
			grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
			grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
			grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
			grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
			grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
			grid2Data[i].data.kbje=odin.round((response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8],2);	
			grid2Data[i].data.aka061=(response.data.queryList_zl[i])[15];
			grid2Data[i].data.ake007=(response.data.queryList_zl[i])[18];
		}
		var obj ={};
		obj.grid1Data=grid1Data;
		obj.grid2Data=grid2Data;
	    var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");							 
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
	
	function changeToUrl3(value, params, record,rowIndex,colIndex,ds){
		var aab001 = value;
		return "<a href=javascript:loadOrgPage('"+aab001+"')>"+aab001+"</a>";
	}
	


	
	//////////////////////////gird的清空/////////////////////////////////÷
	function gridClear(){
        var grid2Store=Ext.getCmp("grid2").store;
        grid2Store.removeAll();   			
        var grid3Store=Ext.getCmp("grid3").store;
        grid3Store.removeAll();   
         var grid20Store=Ext.getCmp("grid20").store;
        grid20Store.removeAll();   
        var grid4Store=Ext.getCmp("grid4").store;
        grid4Store.removeAll();   
         var grid9Store=Ext.getCmp("grid99").store;
        grid9Store.removeAll();  
          var grid5Store=Ext.getCmp("grid5").store;
        grid5Store.removeAll();            	        	       	        		
	}


function getAc02Ac20InfoChange(){
         var aae140=document.all.aae140ac02.value;
         var aae030=document.all.aae030beg.value;
         var aae031=document.all.aae031end.value;
          var aac008_aa=document.all.aac008.value;
          var aac031_aa=document.all.aac031.value;
          if(aac001==null||aac001==''){
          	odin.alert("请先选择人员");
          	return ;
          }
          if(aae030==null||aae030==''){
          	aae030 = 0;
          }
         if(aae031==null||aae031==''){
         	aae031 = 0;
         }
         	
         getAc02Ac20Info(aac001,aae140,aae030,aae031,aac008_aa,aac031_aa,getAc02Ac20InfoSuccess,null);
}

function getAc02Ac20InfoSuccess(response){
	if(response.data==null||response.data=="null"){
		var grid9Store=Ext.getCmp("grid99").store;
		 grid9Store.removeAll(); 
	}else{
		var grid9Store=Ext.getCmp("grid99").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.aaa121_ac02=response.data[i].aaa121_ac02;
	        ab02Data[i].data.aaa121_ac20=response.data[i].aaa121_ac20;
			ab02Data[i].data.aae140=response.data[i].aae140;
			ab02Data[i].data.ezd001=response.data[i].ezd001;
			ab02Data[i].data.aaz289=response.data[i].aaz289;
			ab02Data[i].data.aab033=response.data[i].aab033;
		    ab02Data[i].data.eac070=response.data[i].eac070;
			ab02Data[i].data.aac008=response.data[i].aac008;
			ab02Data[i].data.aab050=response.data[i].aab050;
			ab02Data[i].data.aae041=response.data[i].aae030_ac02;
	        ab02Data[i].data.aae042=response.data[i].aae030_ac20;
	        ab02Data[i].data.aac033=response.data[i].aac033;
	      	ab02Data[i].data.aic001=response.data[i].aic001;
	      	ab02Data[i].data.aic079=response.data[i].aic079;
	      	ab02Data[i].data.tong=response.data[i].tong;
			ab02Data[i].data.aic020=response.data[i].aic020;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.aab001=response.data[i].aab001;
			ab02Data[i].data.aac031=response.data[i].aac031;
		 	ab02Data[i].data.aac013=response.data[i].aac013;
		 	ab02Data[i].data.eac066=response.data[i].eac066;
			ab02Data[i].data.aab004=response.data[i].aab004;	
			ab02Data[i].data.opseno_ac02=response.data[i].opseno_ac02;
			ab02Data[i].data.opseno_ac20=response.data[i].opseno_ac20;
  			if(response.data[i].aac008=="1"&&response.data[i].aac031=="1"){
  				ab02Data[i].data.ryzt="正常参保缴费";
  			}else if(response.data[i].aac008=="1"&&response.data[i].aac031=="3"&&response.data[i].eac070!="0"){
  				ab02Data[i].data.ryzt="在职转退休";
  			}else if(response.data[i].aac008=="1"&&response.data[i].aac031=="3"&&response.data[i].eac070=="0"){
  				ab02Data[i].data.ryzt="中断";
  			}else if(response.data[i].aac008=="1"&&response.data[i].aac031=="2"&&response.data[i].eac070=="0"){
  				ab02Data[i].data.ryzt="暂停缴费";
  			}else if(response.data[i].aac008!="1"&&response.data[i].aac031=="3"&&response.data[i].eac070=="0"){
  				ab02Data[i].data.ryzt="人员终止";
  			}
  				
  		}  	
  		grid9Store.removeAll();
  		grid9Store.add(ab02Data);  	
	}
		
	}
	
	function getHangAccountInfoSuccess(response){
	if(response.data==null||response.data=="null"){
		var accountStore=Ext.getCmp("account").store;
		 accountStore.removeAll(); 
	}else{
  		var accountStore=Ext.getCmp("account").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			 ab02Data[i].data.aaa121_ac02=response.data[i].aaa121_ac02;
             ab02Data[i].data.aaa121_ac20=response.data[i].aaa121_ac20;
  					ab02Data[i].data.aae140=response.data[i].aae140;
  					            ab02Data[i].data.ezd001=response.data[i].ezd001;
  					            ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  		    ab02Data[i].data.eac070=response.data[i].eac070;
  			ab02Data[i].data.aac008=response.data[i].aac008;
  			ab02Data[i].data.aab050=response.data[i].aab050;
  			  ab02Data[i].data.aae041=response.data[i].aae030_ea30;
             ab02Data[i].data.aae042=response.data[i].aae030_ea31;
              ab02Data[i].data.aae043=response.data[i].aae031_ea30;
             ab02Data[i].data.aae044=response.data[i].aae031_ea31;
            ab02Data[i].data.aac033=response.data[i].aac033;
          	ab02Data[i].data.aic001=response.data[i].aic001;
  			ab02Data[i].data.aic020=response.data[i].aic020;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aaz001=response.data[i].aaz001;
  			ab02Data[i].data.aac031=response.data[i].aac031;
  		 			ab02Data[i].data.aac013=response.data[i].aac013;
  		 				ab02Data[i].data.eac066=response.data[i].eac066;
  			ab02Data[i].data.aab004=response.data[i].aab004;	
  				ab02Data[i].data.opseno_ac02=response.data[i].opseno_ac02;
  				ab02Data[i].data.opseno_ac20=response.data[i].opseno_ac20;
  		}  	
  		accountStore.removeAll();
  		accountStore.add(ab02Data);  	
	}
		
	}
	
	function billPrintData(){
		var aae140=document.all.aaa.value;
		odin.billPrint("JX04140001","","RYID "+aac001+" XZLX "+aae140,true);	
	}
	//////////////////获取业务的操作日志////////////////////////////
	function getChangeInfo(grid,rowIndex,e){
       
         var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
        if(opseno==''|| opseno==0){
        	odin.alert('无操作日志信息！');
        	return;
        }
        showOriOpLog(opseno);
	}
	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	

