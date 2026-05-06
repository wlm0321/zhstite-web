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
	  gridClear();
	  aac001=response.aac001;
	  document.all.aac001.value = response.aac001;
	  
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
	 	 getTel(aac001,getTelInfoSuccess,null);	  
    	// getPersonnelInsuranceInfo(aac001,"","currentInsure",getPersonnelInsuranceInfoSuccess,null); 
    	 getAic004(aac001,getAic004Success,null);	 
    	 getaic020yb(aac001,getaic020ybSuccess,null);	            
      }
      LHsave(aac001,"人员基本信息","1");
	}
function LHsave(aac001,describe,biaozhi){
	document.all.aac001_1.value = aac001;
	document.all.describe.value = describe;
	document.all.biaozhi.value = biaozhi;
	odin.submit(CxlhForm,CxlhFormSucc,null);
}	
function CxlhFormSucc(){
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
		document.all.eac304.value=response.data.eac304;
		document.all.eac311.value=response.data.eac311;
		
			
}
	function getTelInfoSuccess(response){
		//alert("1234");
		document.all.mobile_no.value = response.data;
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
		 if(date3!=null && date3!=""){
			var date2=Date.parseDate(date3,'Ymd');
			var workdata=date2.format('Y-m-d');
			if(workdata==""){
	   			document.all.aac007_str.value="";
	 		}else{
	   		    document.all.aac007_str.value=workdata;
	 		}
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
	 		odin.setSelectValue('eac172',response.data.eac172);
	 		odin.setSelectValue('eac173',response.data.eac173);
	 		document.all.eac174.value=response.data.eac174;
	 		document.all.aae013.value=response.data.aae013; 
	 		odin.setSelectValue('eac165',response.data.eac165);
	 		odin.setSelectValue('akc058',response.data.akc058);
	}
	
//	function getPersonnelInsuranceInfoSuccess(response){
//  		var ab02Store=Ext.getCmp("grid1").store;
//  		var ab02Data=new Array(response.data.length);
//  		for(var i=0;i<response.data.length;i++){
//  			ab02Data[i]=new Ext.data.Record({});
//  			var aae030=""+response.data[i].aae030;
//  			var aac033=""+response.data[i].aac033;
//  			if(aae030.length==6){
//  				ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
//  			}else{
//  				ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
//  			}
//            if(aac033.length==6){
//            	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
//            }else{
//            	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
//            }	
//            ab02Data[i].data.aaz159=response.data[i].aaz159;
//                ab02Data[i].data.ezd001=response.data[i].ezd001;
//  			ab02Data[i].data.aae140=response.data[i].aae140;
//  			ab02Data[i].data.aae041=aae030.substr(0,4)+"-"+aae030.substr(4,2);
//  			ab02Data[i].data.aae042=response.data[i].aae031;			
//  			ab02Data[i].data.aic020=response.data[i].aic020;
//  			ab02Data[i].data.aaz289=response.data[i].aaz289;
//  			ab02Data[i].data.aab033=response.data[i].aab033;
//  		    ab02Data[i].data.eac070=response.data[i].eac070;
//  			ab02Data[i].data.aac008=response.data[i].aac008;
//  			ab02Data[i].data.aac031=response.data[i].aac031;
//  			ab02Data[i].data.aic001=response.data[i].aic001;
//  			ab02Data[i].data.aae003=response.data[i].aae003;
//  			ab02Data[i].data.aab004=response.data[i].aab004;
////  			if(response.data[i].eac114!=null&&response.data[i].eac114!=""){
////  			   ab02Data[i].data.eac114=odin.Ajax.formatDateTime(response.data[i].eac114);
////  			}else{
////  			   ab02Data[i].data.eac114="0";
////  			}  			
//  			if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
//  			   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
//  			}else{
//  			   ab02Data[i].data.aae036="0";
//  			}
//  			ab02Data[i].data.aae031=response.data[i].aae031;
//  			var aae031=response.data[i].aae031.toString();
//  			if(aae031.length==8){
//  				ab02Data[i].data.aae042=aae031.substr(0,4)+"-"+aae031.substr(4,2);
//  			}else{
//  				ab02Data[i].data.aae042="0";
//  			}
//  			ab02Data[i].data.aac013=response.data[i].aac013;
//  			ab02Data[i].data.eac066=response.data[i].eac066;
//  		}  	
//  		ab02Store.removeAll();
//  		ab02Store.add(ab02Data);  	
//	}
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
    	if(tab=="tab8"){
    		alert("query()");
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
		LHsave(aac001,"人员缴费信息查询","2");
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
	     LHsave(aac001,"人员未产生应征数查询","2");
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
		var gryjje = 0;
		var grhzje = 0;
		var dwyjje = 0;
		var dwhzje = 0;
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
       		gryjje = gryjje + response.data.ac43Lst[i].aae022;
		  	grhzje = grhzje + response.data.ac43Lst[i].aae023;
		  	dwyjje = dwyjje + response.data.ac43Lst[i].aae020;
		  	dwhzje = dwhzje + response.data.ac43Lst[i].aae021;
  		} 
  		document.all.gryjje.value = gryjje.toFixed(2);
  		document.all.grhzje.value = grhzje.toFixed(2);
  		document.all.dwyjje.value = dwyjje.toFixed(2);
  		document.all.dwhzje.value = dwhzje.toFixed(2);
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
	////////////////////获取网上申报中断的时间//////////////////////////
//	function getTerminateTime(value, params, record,rowIndex,colIndex,ds){
//		var aae217=record.data.aae217;
//		var sel_data;
//		if(value=="A40004"||value=="A40006"){
//			if (odin.cueSelectArrayData.length > 0) {
//					eval("window.aaa121_select = odin.cueSelectArrayData; ");
//			}
//		    if(eval("window.aaa121_select")){
//		            sel_data  = eval("aaa121_select");
//		            for(i=0;i<sel_data.length;i++){
//		                if(sel_data[i][0] == value){
//		                    //Ext.getCmp("grid2").store.getAt(rowIndex).set("aaa121",sel_data[i][1]);
//		                    return "<a href='javascript:getTime("+aac001+","+aae217+");'>"+sel_data[i][1]+"</a>";
//		                }
//		            }
//		    }
//		}else{
//			if (odin.cueSelectArrayData.length > 0) {
//					eval("window.aaa121_select = odin.cueSelectArrayData; ");
//			}
//		    if(eval("window.aaa121_select")){
//		            sel_data  = eval("aaa121_select");
//		            for(i=0;i<sel_data.length;i++){
//		                if(sel_data[i][0] == value){
//		                    //Ext.getCmp("grid2").store.getAt(rowIndex).set("aaa121",sel_data[i][1]);
//		                    return sel_data[i][1];
//		                }
//		            }
//		    }			
//		}
//	}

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
                LHsave(aac001,"人员日志查询","2");
            }
        }
//        if(newTab.getId()=="tab9"){//险种信息
//            tab="tab9";
//            if(aac001!=null&&aac001!=""&&tab9Clicked==false){
//	            document.all.aae140_10.checked =false;
//	  		    document.all.aae140_11.checked =false;
//	  		    document.all.aae140_12.checked =false;
//	  		    document.all.aae140_13.checked =false;
//	            document.all.aae140_14.checked =false;
//	  		    document.all.aae140_20.checked =false;
//	  		    document.all.aae140_21.checked =false;
//	  		    document.all.aae140_23.checked =false;
//	  		    document.all.aae140_25.checked =false;
//	  		    document.all.aae140_26.checked =false;
//	  		    document.all.aae140_30.checked =false;
//	  		    document.all.aae140_31.checked =false;
//	  		    document.all.aae140_40.checked =false;
//	  		    document.all.aae140_41.checked =false;
//	  		    document.all.aae140_50.checked =false;
//                getPersonnelHistoryInsuranceInfo(aac001,getPersonnelHistoryInsuranceInfoSuccess,null);
//                getPersonnelNaturalInsuranceInfo(aac001,getPersonnelNaturalInsuranceInfoSuccess,null,true,true);
//                tab9Clicked=true;
//                aac001_old=aac001;
//            }
//        }  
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
//        if(newTab.getId()=="tab4"){//农保账户  
//        	tab="tab4";
//            if(aac001_old!=aac001){
//	            var grid10Store=Ext.getCmp("grid10").store;
//	            var grid11Store=Ext.getCmp("grid11").store;
//	            grid10Store.removeAll();
//	            grid11Store.removeAll();
//            }
//            if(aac001!=null&&aac001!=""&&tab4Clicked==false){
//                getArchivePersonMedicalBase(aac001,getArchivePersonMedicalBaseSuccess,null);
//                tab4Clicked=true;
//                aac001_old=aac001;
//            }        	
//        }               
        if(newTab.getId()=="tab5"){//养老账户
            tab="tab5";
            if(aac001_old!=aac001){
	            var grid4Store=Ext.getCmp("grid4").store;
	            var grid5Store=Ext.getCmp("grid5").store;
	            grid4Store.removeAll();
	            grid5Store.removeAll();
            }
            if(aac001!=null&&aac001!=""&&tab5Clicked==false){
            	  //var aae140_oldAge=document.all.aaa.value;
               // getOldAgeAccountInfo(aac001,aae140_oldAge,getOldAgeAccountInfoSuccess,getOldAgeAccountInfoFail);
                 // getIca5Info(aac001,aae140_oldAge,getIca5InfoSuccess,getOldAgeAccountInfoFail);     
                tab5Clicked=true;
                aac001_old=aac001;
            }
        }
        if(newTab.getId()=="tab6"){
        	tab="tab6";
        	tab6Clicked=true;
        	getAbnormalInsure(aac001,getAbnormalInsureSucc,null);
        	LHsave(aac001,"人员非正常户信息查询","2");
        }
        if(newTab.getId()=="tab7"){
        	tab="tab7";
        	tab7Clicked=true;
        	payQuery(aac001);
        	LHsave(aac001,"人员财务支付信息查询","2");
        }
        if(newTab.getId()=="tab8"){
        	tab="tab8";
        	tab8Clicked=true;
        	getBZDxx(aac001,bzdsucc,null);
        	//LHsave(aac001,"人员被征地信息查询","2");
        }
//        if(newTab.getId()=="tab6"){//医保账户
//            tab="tab6";
//            odin.setSelectValue("aae140city","");//险种编码
//  		    document.all.akc087.value="";//历年帐户结余金额
//  		    document.all.ekc001.value="";//当前帐户结余金额
//  		    document.all.medicalMoney.value="";	  	
//  		    document.all.eac005.value="";//累计计息积数 
//  		    odin.setSelectValue("aae100","");//当前有效标志
//  		    odin.setSelectValue("eac054","");//医保卡状态
//  		    document.getElementById("citymoney").innerText="0";
//            if(aac001!=null&&aac001!=""&&tab6Clicked==false){
//            	getReceiveCardInfo(aac001,getReceiveCardInfoSuccess,null,true,true);
//            	getMedicalInsureKeyAndValue(aac001,"city",getMedicalInsureKeyAndValueSuccess,null,true,true);
//                iframe.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"&&tab="+tab;
//                tab6Clicked=true;
//                aac001_old=aac001;
//            }
//        }
//        if(newTab.getId()=="tab6_2"){//农保账户
//            tab="tab6_2";
//            odin.setSelectValue("aae140country","");//险种编码
//  		    document.all.akc087country.value="";//历年帐户结余金额
//  		    document.all.ekc001country.value="";//当前帐户结余金额
//  		    document.all.medicalMoneycountry.value="";	  	
//  		    document.all.eac005country.value="";//累计计息积数 
//  		    odin.setSelectValue("aae100country","");//当前有效标志
//  		    odin.setSelectValue("eac054country","");//医保卡状态
//  		    document.getElementById("countrymoney").innerText="0";
//            if(aac001!=null&&aac001!=""&&tab6_2Clicked==false){
//            	getMedicalInsureKeyAndValue(aac001,"country",getMedicalInsureKeyAndValueSuccess2,null,true,true);
//                iframe2.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"&&tab="+tab;
//                tab6_2Clicked=true;
//                aac001_old=aac001;
//            }
//        }        
//        if(newTab.getId()=="tab7"){//医保报销明细
//            tab="tab7";
//            if(aac001_old!=aac001){
//	            var kc24Store=Ext.getCmp("grid7").store;
//	            kc24Store.removeAll();
//            }
//            if(aac001!=null&&aac001!=""&&tab7Clicked==false){
//                var eke054=document.all.eke054.value;
//                var ake010beg=document.all.ake010beg.value;
//                var ake010end=document.all.ake010end.value;
//                var aka078=document.all.aka078.value;
//                var aka030=document.all.aka030.value;
//                var allAccount=document.all.allAccount.checked;
//                var ctiyAccount=document.all.ctiyAccount.checked;
//                var countryAccount=document.all.countryAccount.checked;
//                var medicalAccountState="";
//                if(document.all.aka078.value=="请您选择..."){
//	                 aka078="";
//	            }
//                if(document.all.aka030.value=="请您选择..."){
//	                 aka030="";
//	            }    
//	            if(ctiyAccount==true){
//	            	medicalAccountState="city";
//	            } 
//	            if(countryAccount==true){
//	            	medicalAccountState="country";
//	            } 	           
//                getMedicalDeskAccountInfo(aac001,eke054,ake010beg,ake010end,aka078,aka030,medicalAccountState,getMedicalDeskAccountInfoSuccess,getMedicalDeskAccountInfoFail);
//                tab7Clicked=true;
//                aac001_old=aac001;
//            }
//        } 
//        if(newTab.getId()=="tab8"){//医保黑名单信息
//            tab="tab8";
//            if(aac001_old!=aac001){
//	            var blackListStore=Ext.getCmp("grid6").store;
//	            blackListStore.removeAll();
//	            var grid13Store=Ext.getCmp("grid13").store;
//	            grid13Store.removeAll();
//            }
//            if(aac001!=null&&aac001!=""&&tab8Clicked==false){
//                getMedicalBlackList(aac001,getMedicalBlackListSuccess,getMedicalBlackListFail);
//                getSpecialMedicalBlackList(aac001,getSpecialMedicalBlackListSuccess,getMedicalBlackListFail,true,true);
//                tab8Clicked=true;
//                aac001_old=aac001;
//            }
//        } 
                              
	}
	
	function bzdsucc(response){
		document.all.bab107.value=response.data.bab107;
		document.all.bab110.value=response.data.bab110;
		document.all.bac148.value=response.data.bac148;
		document.all.aac049.value=response.data.aac049;
		document.all.aab301_bzd.value=response.data.aab301;
		document.all.aaf013.value=response.data.aaf013;
		document.all.aaf030.value=response.data.aaf030;
		document.all.bae332.value=response.data.bae332;
		odin.setSelectValue("bae333",response.data.bae333);
		odin.setSelectValue("bac150",response.data.bac150);
		document.all.aae013_bzd.value=response.data.aae013;
		var gridStore=Ext.getCmp("tab8_grid").store;
  		var gridData=new Array(response.data.ac43List.length);
  		for(var i=0;i<response.data.ac43List.length;i++){
  			gridData[i]=new Ext.data.Record({});
	  			if(response.data.bac150=="F"){
		  			gridData[i].data.bzdczje =response.data.ac43List[i].aae058;
		  			gridData[i].data.sbjfbz =response.data.ac43List[i].aae024+response.data.ac43List[i].aae026;
					gridData[i].data.grcjtcz =response.data.ac43List[i].aae020 ;
					gridData[i].data.tccwbz =response.data.ac43List[i].aae024 ;
					gridData[i].data.tcgrcjtcz =response.data.ac43List[i].aae020-response.data.ac43List[i].aae024 ;
					gridData[i].data.bcsbjf =response.data.ac43List[i].aae026 ;
					gridData[i].data.bcgrcjtcz =response.data.ac43List[i].aae028-response.data.ac43List[i].aae026 ;
					gridData[i].data.ylqbz =0;
	  			}else{
	  				gridData[i].data.bzdczje =response.data.ac43List[i].aae058;
		  			gridData[i].data.sbjfbz =response.data.ac43List[i].aae020;
					gridData[i].data.grcjtcz =response.data.ac43List[i].aae022 ;
					gridData[i].data.tccwbz =0 ;
					gridData[i].data.tcgrcjtcz =0;
					gridData[i].data.bcsbjf =response.data.ac43List[i].aae020 ;
					gridData[i].data.bcgrcjtcz =response.data.ac43List[i].aae022 ;
					gridData[i].data.ylqbz =response.data.ac43List[i].aae024 ;
	  			}
  			}	
  			gridStore.removeAll();
			gridStore.add(gridData);
			
			var gridStore1=Ext.getCmp("tab8_grid_1").store;
  		var gridData1=new Array(response.data.ac60ac61List.length);
  		for(var i=0;i<response.data.ac60ac61List.length;i++){
  			gridData1[i]=new Ext.data.Record({});
  			gridData1[i].data.eae007 =response.data.ac60ac61List[i].eae007;
  			gridData1[i].data.eae008 =response.data.ac60ac61List[i].eae008;
  			gridData1[i].data.aae116 =response.data.ac60ac61List[i].aae116;
			gridData1[i].data.aae145 =response.data.ac60ac61List[i].aae145;
			gridData1[i].data.aae008 =response.data.ac60ac61List[i].aae008 ;
			gridData1[i].data.aae010 =response.data.ac60ac61List[i].aae010;
			gridData1[i].data.eaz049 =response.data.ac60ac61List[i].eaz049 ;
			gridData1[i].data.aae009 =response.data.ac60ac61List[i].aae009;
			gridData1[i].data.eac014 =response.data.ac60ac61List[i].eac014;
			gridData1[i].data.eac015 =response.data.ac60ac61List[i].eac015;
			gridData1[i].data.aac001 =response.data.ac60ac61List[i].aac001;
			gridData1[i].data.aae019 =response.data.ac60ac61List[i].aae019;
			gridData1[i].data.aaa037 =response.data.ac60ac61List[i].aaa037;
			gridData1[i].data.aae041 =response.data.ac60ac61List[i].aae041;
			gridData1[i].data.aae042 =response.data.ac60ac61List[i].aae042;
  			}	
  			gridStore1.removeAll();
			gridStore1.add(gridData1);
			
			var gridStore2=Ext.getCmp("tab8_grid_2").store;
  		var gridData2=new Array(response.data.ac82ac83List.length);
  		for(var i=0;i<response.data.ac82ac83List.length;i++){
  			gridData2[i]=new Ext.data.Record({});
  			gridData2[i].data.eae014 =response.data.ac82ac83List[i].eae014;
  			gridData2[i].data.eaz047 =response.data.ac82ac83List[i].eaz047;
  			gridData2[i].data.eac046 =response.data.ac82ac83List[i].eac046;
			gridData2[i].data.aae145 =response.data.ac82ac83List[i].aae145;
			gridData2[i].data.aae008 =response.data.ac82ac83List[i].aae008;
			gridData2[i].data.aae010 =response.data.ac82ac83List[i].aae010;
			gridData2[i].data.eaz049 =response.data.ac82ac83List[i].eaz049;
			gridData2[i].data.aae009 =response.data.ac82ac83List[i].aae009;
			gridData2[i].data.eac014 =response.data.ac82ac83List[i].eac014;
			gridData2[i].data.eac015 =response.data.ac82ac83List[i].eac015;
			gridData2[i].data.aae019 =response.data.ac82ac83List[i].aae019;
			//gridData2[i].data.aaa037 =response.data.ac82ac83List[i].aaa037;
			//gridData2[i].data.eac064 =response.data.ac82ac83List[i].eac064;
			gridData2[i].data.aae002 =response.data.ac82ac83List[i].aae002;
  			}	
  			gridStore2.removeAll();
			gridStore2.add(gridData2);
	}
	
	function gettab8_1dbclick(grid,rowIndex,e){
		var grid = odin.ext.getCmp('tab8_grid_1');
		var aac001 = grid.store.getAt(rowIndex).get('aac001');
		var obj ={};
		obj.aac001=aac001;
		obj.eaz047=null;
 		var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivequery/ArchiveQuery_daiyumx.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");
		
	}
	
	
	
	function gettab8_2dbclick(grid,rowIndex,e){
		var grid = odin.ext.getCmp('tab8_grid_2');
		var eaz047 = grid.store.getAt(rowIndex).get('eaz047');
		var obj ={};
		obj.aac001=null;
		obj.eaz047=eaz047;
 		var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivequery/ArchiveQuery_daiyumx.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");
		
	}
	
	function getAbnormalInsureSucc(response){
		var ab01Store=Ext.getCmp("ab01").store;
		var ab01Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			ab01Data[i] = new Ext.data.Record(response.data[i]);
			ab01Data[i].data.aab001=response.data[i].aab001;
			ab01Data[i].data.aab004=response.data[i].aab004;
			ab01Data[i].data.aae160=response.data[i].aae160;
			ab01Data[i].data.aae035=response.data[i].aae035;
			ab01Data[i].data.aae036=response.data[i].aae036;
			ab01Data[i].data.aae161=response.data[i].aae161;
			ab01Data[i].data.aae011=response.data[i].aae011;
			ab01Data[i].data.aae012=response.data[i].aae012;
			ab01Data[i].data.aae014=response.data[i].aae014;
			ab01Data[i].data.aae015=response.data[i].aae015;
		}  		
		ab01Store.removeAll();
		ab01Store.add(ab01Data); 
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
        LHsave(aac001,"人员养老账户查询","2");     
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

  	/**	//人员养老实时账户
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
  		oldageRealtimeStore.add(oldageRealtimeData);	**/	
	}
	function  getOldAgeAccountInfoFail(response){
	    odin.showErrorMessage(response);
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
	function getMedicalAccountInfoSuccess2(response){
  		odin.setSelectValue("aae140country",response.data.medicalPara.aae140);//险种编码
  		document.all.akc087country.value=response.data.medicalPara.akc087;//历年帐户结余金额
  		document.all.ekc001country.value=response.data.medicalPara.ekc001;//当前帐户结余金额
  		document.all.medicalMoneycountry.value=response.data.medicalPara.medicalMoney;
  		document.all.eac005country.value=response.data.medicalPara.eac005;//累计计息积数 
  		odin.setSelectValue("aae100country",response.data.medicalPara.aae100);//当前有效标志
  		odin.setSelectValue("eac054country",response.data.medicalPara.eac054);//医保卡状态			
	}
	
	function  getMedicalAccountInfoFail(response){
	    odin.showErrorMessage(response);
	}
	////////////////查询人员医疗保险待遇支付台账信息///////////////////////  
	function  getMedicalDeskAccountInfoSuccess(response){
  		var kc24Store=Ext.getCmp("grid7").store;
  		var kc24Data=new Array();
  		for(var i=0;i<response.data.kc24Lst.length;i++){
  			kc24Data[i]=new Ext.data.Record({});
  		    kc24Data[i].data.aaz107name=response.data.kc24Lst[i].aaz107name;
            kc24Data[i].data.aka030=response.data.kc24Lst[i].aka030;
            kc24Data[i].data.aka130=response.data.kc24Lst[i].aka130;
            kc24Data[i].data.aaz216=response.data.kc24Lst[i].aaz216;
            kc24Data[i].data.akc196=response.data.kc24Lst[i].akc196;
            kc24Data[i].data.eke060=response.data.kc24Lst[i].eke060;
            kc24Data[i].data.ekc005=response.data.kc24Lst[i].ekc005;
            kc24Data[i].data.ake051=response.data.kc24Lst[i].ake051;          
            kc24Data[i].data.elc007=response.data.kc24Lst[i].elc007;
            kc24Data[i].data.akc264=response.data.kc24Lst[i].akc264;
            kc24Data[i].data.ake039=response.data.kc24Lst[i].ake039;//统筹基金支出
            kc24Data[i].data.ake043=response.data.kc24Lst[i].ake043;//专项医疗基金
            kc24Data[i].data.ake035=response.data.kc24Lst[i].ake035;//补助基金支出
            kc24Data[i].data.ake029=response.data.kc24Lst[i].ake029;//大额救助医疗基金支出
            kc24Data[i].data.eke024=response.data.kc24Lst[i].eke024;//劳模补助支出
            kc24Data[i].data.akb067=response.data.kc24Lst[i].akb067-response.data.kc24Lst[i].eke080;//个人现金支付
            kc24Data[i].data.ake034=response.data.kc24Lst[i].ake034;//卡付           
            kc24Data[i].data.akb081=response.data.kc24Lst[i].akb081;
            kc24Data[i].data.ake010=response.data.kc24Lst[i].ake010;
            kc24Data[i].data.aae030=response.data.kc24Lst[i].aae030;
            kc24Data[i].data.aae031=response.data.kc24Lst[i].aae031;   	
            kc24Data[i].data.eke080=response.data.kc24Lst[i].eke080; 
            
        }
  		kc24Store.removeAll();
  		kc24Store.add(kc24Data);   	
	 }
	 function  getMedicalDeskAccountInfoFail(response){
	    odin.showErrorMessage(response);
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
     //////////////////////医保黑名单信息///////////////////////
     function  getMedicalBlackListSuccess(response){	
  		var blackListStore=Ext.getCmp("grid6").store;
  		var blackListData=new Array(response.data.kc53Lst.length);
  		for(var i=0;i<response.data.kc53Lst.length;i++){
  			blackListData[i]=new Ext.data.Record({});
            blackListData[i].data.eae020=response.data.kc53Lst[i].eae020;	
            blackListData[i].data.eaz025=response.data.kc53Lst[i].eaz025;
            if(response.data.kc53Lst[i].eaa033!=null&&response.data.kc53Lst[i].eaa033!=""){	
               blackListData[i].data.eaa033=odin.Ajax.formatDateTime(response.data.kc53Lst[i].eaa033);	
            }
            if(response.data.kc53Lst[i].eaa034!=null&&response.data.kc53Lst[i].eaa034!=""){
               blackListData[i].data.eaa034=odin.Ajax.formatDateTime(response.data.kc53Lst[i].eaa034);	
            }   
            blackListData[i].data.eaz026=response.data.kc53Lst[i].eaz026;	
            blackListData[i].data.aae011=response.data.kc53Lst[i].aae011;	
            if(response.data.kc53Lst[i].aae036!=null&&response.data.kc53Lst[i].aae036!=""){
               blackListData[i].data.aae036=odin.Ajax.formatDateTime(response.data.kc53Lst[i].aae036);
            }
            blackListData[i].data.aae014=response.data.kc53Lst[i].aae014;
            if(response.data.kc53Lst[i].aae015!=null&&response.data.kc53Lst[i].aae015!=""){	       
               blackListData[i].data.aae015=odin.Ajax.formatDate(response.data.kc53Lst[i].aae015);	
            }
            blackListData[i].data.aae016=response.data.kc53Lst[i].aae016;	
            blackListData[i].data.aae013=response.data.kc53Lst[i].aae013;
        }
  		blackListStore.removeAll();
  		blackListStore.add(blackListData);        
     }
     
     //////////////////////医保异地安置黑名单信息///////////////////////
     function getSpecialMedicalBlackListSuccess(response){	
  		var grid13Store=Ext.getCmp("grid13").store;
  		var grid13Data=new Array();
  		if(response.data!=null){
	  		for(var i=0;i<response.data.length;i++){
	  			grid13Data[i]=new Ext.data.Record({});		
	            grid13Data[i].data.eae020=response.data[i].aae140;	
	            grid13Data[i].data.eaz025=response.data[i].aka083;
	            grid13Data[i].data.eaa033=response.data[i].aae030;	
	            if (response.data[i].aae031=="0"){
	            	grid13Data[i].data.eaa034="";
	            }else{
	                grid13Data[i].data.eaa034=response.data[i].aae031;	
	            }
	            if(response.data[i].aka084=="0"){
	            	grid13Data[i].data.eaz026="1";
	            }else{
	            	grid13Data[i].data.eaz026="0";
	            }	
	            grid13Data[i].data.aae011=response.data[i].aae011;	
	            if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
	               grid13Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
	            }
	            grid13Data[i].data.aae014=response.data[i].aae014;
	            if(response.data[i].aae015!=null&&response.data[i].aae015!=""){	       
	               grid13Data[i].data.aae015=odin.Ajax.formatDate(response.data[i].aae015);	
	            }
	            grid13Data[i].data.aae016=response.data[i].aae016;	
	            grid13Data[i].data.aae013=response.data[i].aae013;
	        }
	  		grid13Store.removeAll();
	  		grid13Store.add(grid13Data);  
  		}       	
     }
     
     function  getMedicalBlackListFail(response){
        odin.showErrorMessage(response);
     }
//     //////////////////////////人员参保险种信息//////////////////////////////////
//     function getPersonnelNaturalInsuranceInfoSuccess(response){
//  		for(var i=0;i<response.data.length;i++){		
//  		var aae140=response.data[i].aae140;
//	  		switch (aae140){ 		   
//	           case "10" : document.all.aae140_10.checked =true;break;
//	  		   case "11" : document.all.aae140_11.checked =true;break;
//	  		   case "12" : document.all.aae140_12.checked =true;break;
//	  		   case "13" : document.all.aae140_13.checked =true;break;
//	           case "14" : document.all.aae140_14.checked =true;break;
//	  		   case "20" : document.all.aae140_20.checked =true;break;
//	  		   case "21" : document.all.aae140_21.checked =true;break;
//	  		   case "23" : document.all.aae140_23.checked =true;break;
//	  		   case "25" : document.all.aae140_25.checked =true;break;
//	  		   case "26" : document.all.aae140_26.checked =true;break;
//	  		   case "30" : document.all.aae140_30.checked =true;break;
//	  		   case "31" : document.all.aae140_31.checked =true;break;
//	  		   case "40" : document.all.aae140_40.checked =true;break;
//	  		   case "41" : document.all.aae140_41.checked =true;break;
//	  		   case "50" : document.all.aae140_50.checked =true;break;
//	  		}
//  		}     	
//     }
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
  			
  		//iframe.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"";		  		     					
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
       if(response.data!=null&&response.data!=''){
            getMedicalAccountInfo(aac001,response.data[0].key,getMedicalAccountInfoSuccess,getMedicalAccountInfoFail); 
            getMedicalAccountByAccountState(aac001,"city",getMedicalAccountCitySuccess,null,true,true);	     	
       }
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
       if(response.data!=null&&response.data!=''){
       	   getMedicalAccountInfo(aac001,response.data[0].key,getMedicalAccountInfoSuccess2,getMedicalAccountInfoFail); 
       	   getMedicalAccountByAccountState(aac001,"country",getMedicalAccountCountrySuccess,null,true,true);	 	 
       }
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
//         var accountStore=Ext.getCmp("account").store;
//        accountStore.removeAll();  
        //var grid5Store=Ext.getCmp("grid5").store;
       // grid5Store.removeAll();  
//        var grid6Store=Ext.getCmp("grid6").store;
//        grid6Store.removeAll(); 
//        var grid7Store=Ext.getCmp("grid7").store;
//        grid7Store.removeAll();   	
//        var grid10Store=Ext.getCmp("grid10").store;
//        grid10Store.removeAll();  
//        var grid11Store=Ext.getCmp("grid11").store;
//        grid11Store.removeAll();                          	        	       	        		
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
	   // getHangAccountInfo(aac001,aae140,aae030,aae031,aac008_aa,aac031_aa,getHangAccountInfoSuccess,null);
	   LHsave(aac001,"人员参保信息查询","2");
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
	
	
	
	
		///////////////////界面还原///////////////////////////
	function showpayOriOpLog(grid,rowIndex,e){
		var payListStore=Ext.getCmp("ad13").store;
		var opseno = payListStore.data.itemAt(rowIndex).get('opseno');
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	
	
	function payQuery(aac001){
	    
		var querySQL = "Select g.Opseno, a.Eac001, a.Aac003, a.aae135,sbp_public.f_get_codeview('AAA121',c.aaa121) aaa121, b.Ead031, b.Ead185, d.Ead151," +
				"(Select Sum(Ead041) From Ad13 Where Ead030 = d.Ead030),d.Ead153,c.aae013 " +
				"From Ac01 a,(Select Aac001, Ead028, Ead185, Ead031  From Ad11  " +
				"Union All  Select Aac001, Ead028, Aae079 Ead185, Ead168 Ead031 From Ad10) b," +
				"Ad13 c, Aa50 e, Ae02 f, Operationaudit g, Ad16 d " +
				"Where a.Aac001 = b.Aac001 And b.Ead028 = c.Ead028 And c.Ead030 = d.Ead030(+) " +
				"And c.Aaz308 = e.Aaz308(+) And e.Aaz002 = f.Aaz002(+)  And f.Aaz002 = g.Seno(+) " +
				"And a.aac001 = "+aac001 + " order by c.aae036";		

    	var params = {};
    	//odin.alert(querySQL);
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('ad13', params);
	}
	
	function getAic004Success(response){
		var aic004=response.data.aic004;
		var aic005=response.data.aic005;
		if(aic004!=""&&aic004!=null){
			odin.setSelectValue("aic004",aic004);
		}
		if(aic005!=""&&aic005!=null){
			document.all.aic005.value=aic005;
		}
		
	}
	function getAic005Success(response){
		var aic005=response.data;
		if(aic005!=""&&aic005!=null){
			document.all.aic005.value=aic005;
		}
	}
	function getaic020ybSuccess(response){
		var aic020yb=response.data;
		if(aic020yb!=""&&aic020yb!=null){
			document.all.aic020yb.value=aic020yb;
		}
	}
		
	

