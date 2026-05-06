var aaz001_old;
var aaz001;
function getOrgInfo(response){
 //odin.formClear(document.clearForm); 
	 if(response.data.aaz001!=aaz001){
	  	 aaz001_old=aaz001;
		 document.all.aaz001.value=response.data.aaz001;
		 aaz001=response.data.aaz001
	 } 
	var aab001=response.data.aab001;
  	findOrgInfo(aab001,getInfoSuccess,null);
  //getOrgAccInfo(eab001,getOrgAccInfoSuccess,null);
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}
function getInfoSuccess(response){
    document.all.aae006.value = response.data.aae006;
    document.all.aab030.value = response.data.aab030;
    if(response.data.eab029!=null&response.data.eab029!='')//单位规模
	{
	    var f7="aaa102 = "+response.data.eab029;
		odin.loadDataForSelectStore('eab029','EAB029',null,f7,true);
		odin.setSelectValue("eab029",response.data.eab029);
	}
	else
		odin.setSelectValue("eab029","");
	odin.reSetSelectData("eab029",'');
    if(response.data.aab023!=null&response.data.aab023!='')//主管部门
	{
    	var f5="aaa102 = "+response.data.aab023;
	    odin.loadDataForSelectStore('aab023','AAB023',null,f5,true);
	    odin.setSelectValue("aab023",response.data.aab023);
	}
	else
		odin.setSelectValue("aab023","");
	odin.reSetSelectData("aab023",'');
    if(response.data.aab021!=null&response.data.aab021!='')//隶属关系
	{
    	var f6="aaa102 = "+response.data.aab021;
	    odin.loadDataForSelectStore('aab021','AAB021',null,f6,true);
	    odin.setSelectValue("aab021",response.data.aab021);
	}
	else
		odin.setSelectValue("aab021","");
	odin.reSetSelectData("aab021",'');
    document.all.aab003.value = response.data.aab003;
    if(response.data.eab026!=null&&response.data.eab026!='')//单位当前状态
    {
		var f="aaa102 = "+response.data.eab026;
		odin.loadDataForSelectStore('eab026','EAB026',null,f,true);
		odin.setSelectValue("eab026",response.data.eab026);
    }
	else
		odin.setSelectValue("eab026","");
	odin.reSetSelectData("eab026",'');
    if(response.data.eab014!=null&&response.data.eab014!='')//单位属性
    {
    	var f3="aaa102 = "+response.data.eab014;
	    odin.loadDataForSelectStore('eab014','EAB014',null,f3,true);
	    odin.setSelectValue("eab014",response.data.eab014);
    }
	else
		odin.setSelectValue("eab014","");
	odin.reSetSelectData("eab014",'');
    document.all.aae007.value = response.data.aae007;
    if(response.data.aab019!=null&&response.data.aab019!='')//单位类型
    {
    	var f1="aaa102 = "+response.data.aab019;
	    odin.loadDataForSelectStore('aab019','AAB019',null,f1,true);
	    odin.setSelectValue("aab019",response.data.aab019);
    }
	else
		odin.setSelectValue("aab019","");
	odin.reSetSelectData("aab019",'');
	if(response.data.aab020!=null&&response.data.aab020!='')//经济类型
	{
    	var f2="aaa102 = "+response.data.aab020;
	    odin.loadDataForSelectStore('aab020','AAB020',null,f2,true);
	    odin.setSelectValue("aab020",response.data.aab020);
	}
	else
		odin.setSelectValue("aab020","");
	odin.reSetSelectData("aab020",'');
    if(response.data.eab025!=null&&response.data.eab025!='')//所属行业（大）
    {
    	var f8="aaa102 = "+response.data.eab025;
	    odin.loadDataForSelectStore('eab025','EAB025',null,f8,true);
	    odin.setSelectValue("eab025",response.data.eab025);
    }
	else
		odin.setSelectValue("eab025","");
	odin.reSetSelectData("eab025",'');
    if(response.data.aab022!=null&response.data.aab022!='')//所属行业（小）
	{
    	var f9="aaa102 = "+response.data.aab022;
	    odin.loadDataForSelectStore('aab022','AAB022',null,f9,true);
	    odin.setSelectValue("aab022",response.data.aab022);
	}
	else
		odin.setSelectValue("aab022","");
	odin.reSetSelectData("aab022",'');
    if(response.data.aaa149!=null&response.data.aaa149!='')//行业风险类别
    {
		var f11="aaa102 = "+response.data.aaa149;
	    odin.loadDataForSelectStore('aaa149','AAA149',null,f11,true);
	    odin.setSelectValue("aaa149",response.data.aaa149);
    }
	else
		odin.setSelectValue("aaa149","");
	odin.reSetSelectData("aaa149",'');
	if(response.data.aaa148!=null&&response.data.aaa148!='')//特殊行业类别
    {
		var f12="aaa102 = "+response.data.aaa148;
	    odin.loadDataForSelectStore('aaa148','AAA148',null,f12,true);
	    odin.setSelectValue("aaa148",response.data.aaa148);
    } 
	else
		odin.setSelectValue("aaa148","");
	odin.reSetSelectData("aaa148",'');
    if(response.data.aab301!=null&&response.data.aab301!='')//所属行政区
    {
    	var f13="aaa102 = "+response.data.aab301;
	    odin.loadDataForSelectStore('aab301','AAB301',null,f13,true);
	    odin.setSelectValue("aab301",response.data.aab301);
    }
	else
		odin.setSelectValue("aab301","");
	odin.reSetSelectData("aab301",'');
    if(response.data.eab009!=null&response.data.eab009!='')//所属镇、街道
	{
    	var f14="aaa102 = "+response.data.eab009;
	    odin.loadDataForSelectStore('eab009','EAB009',null,f14,true);
	    odin.setSelectValue("eab009",response.data.eab009);
	}
	else
		odin.setSelectValue("eab009","");
	odin.reSetSelectData("eab009",'');
    if(response.data.eab030!=null&response.data.eab030!='')//所属村、社区
	{
    	var f15="aaa102 = "+response.data.eab030;
	    odin.loadDataForSelectStore('eab030','EAB030',null,f15,true);
	    odin.setSelectValue("eab030",response.data.eab030);
	}
	else
		odin.setSelectValue("eab030","");
	odin.reSetSelectData("eab030",'');
	
	if(response.data.tcq001!=null&response.data.tcq001!='')//统筹内外
	{
    	var f16="aaa102 = "+response.data.tcq001;
	    odin.loadDataForSelectStore('tcq001','TCQ001',null,f16,true);
	    odin.setSelectValue("tcq001",response.data.tcq001);
	}
	else
		odin.setSelectValue("tcq001","");
	odin.reSetSelectData("tcq001","");
    if(response.data.aab006!=null&response.data.aab006!='')//执照种类
	{
    	var f10="aaa102 = "+response.data.aab006;
	    odin.loadDataForSelectStore('aab006','AAB006',null,f10,true);
	    odin.setSelectValue("aab006",response.data.aab006);
	}
	else
		odin.setSelectValue("aab006","");
	odin.reSetSelectData("aab006",'');
    document.all.aab007.value = response.data.aab007;
    document.all.aab008.value = response.data.aab008;
    document.all.aae048.value = response.data.aae048;
    document.all.aae049.value = response.data.aae049;
    document.all.aae051.value = response.data.aae051;
    document.all.aae047.value = response.data.aae047;
    document.all.aae048.value = response.data.aae048;
    document.all.aae049.value = response.data.aae049;
    document.all.aae051.value = response.data.aae051;
    document.all.aae047.value = response.data.aae047;
    document.all.aae045.value = response.data.aae045;
    document.all.aae046.value = response.data.aae046;
    document.all.aae005.value = response.data.aae005;
    document.all.aae004.value = response.data.aae004;
    document.all.eac101.value = response.data.eac101;
    document.all.eac150.value = response.data.eac150;
   if(response.data.eab031!=null&&response.data.eab031!='')//双低标志
   {
    	var f4="aaa102 = "+response.data.eab031;
	    odin.loadDataForSelectStore('eab031','EAB031',null,f4,true);
	    odin.setSelectValue("eab031",response.data.eab031);
   }
	else
		odin.setSelectValue("eab031","");
	odin.reSetSelectData("eab031",'');
    document.all.aae013.value = response.data.aae013;
    document.all.eac153.value = response.data.eac153;
    document.all.eac154.value = response.data.eac154;
    document.all.eac155.value = response.data.eac155;
    var eab034=response.data.eab034.toString();//工商有效期限-开始日期
	if(response.data.eab034==""){
	    document.all.eab034.value="";
	}else{
		document.all.eab034.value=eab034.substring(0,4)+"-"+eab034.substring(4,6)+"-"+eab034.substring(6,8);
	}
	var eab035=response.data.eab035.toString();//工商有效期限-结束日期
	if(response.data.eab035==""){
	    document.all.eab035.value="";
	}else{
		document.all.eab035.value=eab035.substring(0,4)+"-"+eab035.substring(4,6)+"-"+eab035.substring(6,8);
	}
}
////////////////////险种信息////////////////
function getInsureInfoSuccess(response){
	    var ab02Store=odin.ext.getCmp("grid1").store;
	    if(response.data!=null&&response.data.length>0){
	    	var ab02Data=new Array(response.data.length);
  			var aaz001=document.all.aaz001.value; 
  			for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new odin.ext.data.Record({});
	  			ab02Data[i].data.aaz308=response.data[i].aaz308;
	  			ab02Data[i].data.aaa121=response.data[i].aaa121;
	  			ab02Data[i].data.aae140=response.data[i].aae140;
	  			ab02Data[i].data.aaz289=response.data[i].aaz289;
	  			ab02Data[i].data.aab051=response.data[i].aab051;
	  			ab02Data[i].data.aab033=response.data[i].aab033;
	  			ab02Data[i].data.ezd001=response.data[i].ezd001;
	  			ab02Data[i].data.aab050=response.data[i].aab050;
	  			ab02Data[i].data.eac086=response.data[i].eac086;
	  			ab02Data[i].data.aae011=response.data[i].aae011;
	  			ab02Data[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
	  			ab02Data[i].data.aae030=response.data[i].aae030;
	  			ab02Data[i].data.opseno=response.data[i].opseno;
	  			
          }      			
	    }
  		 ab02Store.removeAll();
  		 ab02Store.add(ab02Data);  		
  }
  ////////////////变动信息///////////////
  function getOrgArchiveQuerySuccess(response){
		var orgChangeStore=odin.ext.getCmp("grid2").store;
  		var orgChangeData=new Array(response.data.orgChangeLst.length);
  		for(var i=0;i<response.data.orgChangeLst.length;i++){
  			orgChangeData[i]=new odin.ext.data.Record({});
  			orgChangeData[i].data.aae284=response.data.orgChangeLst[i].aae284; 
  			orgChangeData[i].data.aae014=response.data.orgChangeLst[i].aae014;
            orgChangeData[i].data.aae002=response.data.orgChangeLst[i].aae002;	
            orgChangeData[i].data.aaz002=response.data.orgChangeLst[i].aaz002;	
            orgChangeData[i].data.aaa121=response.data.orgChangeLst[i].aaa121;//业务类型		
  			orgChangeData[i].data.aae217=response.data.orgChangeLst[i].aae217;
  			orgChangeData[i].data.aae218=response.data.orgChangeLst[i].aae218;
  			orgChangeData[i].data.aae011=response.data.orgChangeLst[i].aae011;		
  			orgChangeData[i].data.opseno=response.data.orgChangeLst[i].opseno;
  			orgChangeData[i].data.changeFlag=response.data.orgChangeLst[i].changeFlag;
  			orgChangeData[i].data.archiveFlag=response.data.orgChangeLst[i].archiveFlag;	
  			if(response.data.orgChangeLst[i].changeFlag==true){
  			    orgChangeData[i].data.change="单位参保关系变更";
  			}
  			if(response.data.orgChangeLst[i].archiveFlag==true){
  			    orgChangeData[i].data.change="单位基本信息变更";
  			}  					
  			}
  		orgChangeStore.removeAll();
  		orgChangeStore.add(orgChangeData);  	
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
	function clear(){
	odin.reset();
	}

	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aaz002=record.data.aaz002;
       var changeFlag=record.data.changeFlag;
       var archiveFlag=record.data.archiveFlag;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aaz002+","+changeFlag+","+archiveFlag+");'>"+value+"</a>";
	   }   
	}
	////////////////////打开变动信息////////////////////
	function openWindow(sno,changeFlag,archiveFlag){
		if(sno!=null&&sno!=""&&changeFlag==true&&archiveFlag==false){
			var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/archivequery_orginsurearchivechange.jsp?aaz002="+sno+"&changeFlag="+changeFlag+"&archiveFlag="+archiveFlag,null,"help:no;status:no;dialogWidth:32;dialogHeight:24");
		}
		if(sno!=null&&sno!=""&&changeFlag==false&&archiveFlag==true){
			var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/archivequery_orgarchivechange.jsp?aaz002="+sno+"&changeFlag="+changeFlag+"&archiveFlag="+archiveFlag,null,"help:no;status:no;dialogWidth:32;dialogHeight:24");
		}				
    }	
    /////下拉框中的险种信息////
    function  getInsureSuccess(response){ 
	   odin.reSetSelectData('aae140',response.data); 
	   odin.setSelectValue('aae140',response.data[0].key);
	   //var aae140=document.all.aae140.value;  
	 }
	 function getAb02InfoChange(){
		 var aaz001=document.all.aaz001.value;
         var aae140=document.all.aae140ab02.value;
         var aae030=document.all.aae030beg.value;
         var aae031=document.all.aae031end.value;
         var aab051=document.all.aab051ab02.value;
         if(aae030==null||aae030=='')
         	aae030 = 0;
         if(aae031==null||aae031=='')
         	aae031 = 0;
        
	     getAb02Info(aaz001,aae140,aae030,aae031,aab051,getInsureInfoSuccess,null);
	     getHangAccountInfo(aaz001,aae140,aae030,aae031,aab051,getHangAccountInfoSuccess,null,true,true);
	}
	////////////////////险种信息////////////////
function getInsureInfoSuccess(response){
	    var ab02Store=odin.ext.getCmp("grid1").store;
	    if(response.data!=null&&response.data.length>0){
	    	var ab02Data=new Array(response.data.length);
  			var aaz001=document.all.aaz001.value; 
  			for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new odin.ext.data.Record({});
	  			ab02Data[i].data.aaz308=response.data[i].aaz308;
	  			ab02Data[i].data.aaa121=response.data[i].aaa121;
	  			ab02Data[i].data.aae140=response.data[i].aae140;
	  			ab02Data[i].data.aaz289=response.data[i].aaz289;
	  			ab02Data[i].data.aab051=response.data[i].aab051;
	  			ab02Data[i].data.aab033=response.data[i].aab033;
	  			ab02Data[i].data.ezd001=response.data[i].ezd001;
	  			ab02Data[i].data.aab050=response.data[i].aab050;
	  			ab02Data[i].data.eac086=response.data[i].eac086;
	  			ab02Data[i].data.aae011=response.data[i].aae011;
	  			ab02Data[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
	  			ab02Data[i].data.aae030=response.data[i].aae030;
	  			ab02Data[i].data.opseno=response.data[i].opseno;
	  			
          }      			
	    }
  		 ab02Store.removeAll();
  		 ab02Store.add(ab02Data);  		
  }
    ////////////////////获取单位历史参保信息成功/////////////////////////
    function getHangAccountInfoSuccess(response){
  		var accountStore=odin.ext.getCmp("account").store;
  		if(response.data!=null&&response.data.length>0){
  			var accountData=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
	  			accountData[i]=new odin.ext.data.Record({});
	  			accountData[i].data.aaz308=response.data[i].aaz308;
	  			accountData[i].data.aaa121=response.data[i].aaa121;
	  			accountData[i].data.aae140=response.data[i].aae140;
	  			accountData[i].data.aaz289=response.data[i].aaz289;
	  			accountData[i].data.aab051=response.data[i].aab051;
	  			accountData[i].data.aab033=response.data[i].aab033;
	  			accountData[i].data.ezd001=response.data[i].ezd001;
	  			accountData[i].data.aab050=response.data[i].aab050;
	  			accountData[i].data.eac086=response.data[i].eac086;
	  			accountData[i].data.aae011=response.data[i].aae011;
	  			accountData[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
	  			accountData[i].data.aae030=response.data[i].aae030;
	  			accountData[i].data.aae031=response.data[i].aae031;
	  			accountData[i].data.opseno=response.data[i].opseno;
  			}  		
  		}
  		accountStore.removeAll();
  		accountStore.add(accountData); 		    
    }
       ////////////////////tab触发事件///////////////////////////
    function beforeTabChange(tabPanel,newTab,currentTab){
           var aaz001=document.all.aaz001.value;
           var aae140=document.all.aae140ab02.value;
           var aae030=document.all.aae030beg.value;
           var aae031=document.all.aae031end.value;
           var aab051=document.all.aab051ab02.value;
           if(aae030==null||aae030=='')
         	aae030 = 0;
           if(aae031==null||aae031=='')
         	aae031 = 0;
         	
           if(newTab.getId()=="tab2"){//险种信息
            if(aaz001!=null&&aaz001!=""){
                getAb02Info(aaz001,aae140,aae030,aae031,aab051,getInsureInfoSuccess,null);
                getHangAccountInfo(aaz001,aae140,aae030,aae031,aab051,getHangAccountInfoSuccess,null,true,true);
            }
         } 
         if(newTab.getId()=="tab3"){//在职职工花名册   
            var aab001=document.all.aab001.value;
            var tablename="AC20";
            if(aab001!=null&&aab001!=""&&aaz001!=aaz001_old){
            	iframe.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_employee_second.jsp?aab001="+aab001+"&tablename="+tablename;
            }
        }
         if(newTab.getId()=="tab4"){//双缴双保职工花名册   
            var aab001=document.all.aab001.value;
            var tablename="AC25";
            if(aab001!=null&&aab001!=""&&aaz001!=aaz001_old){
            	iframe2.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_employee_second.jsp?aab001="+aab001+"&tablename="+tablename;
            }
        }
         if(newTab.getId()=="tab5"){//退休人员名册        
            if(aaz001!=null&&aaz001!=""){
            	iframe1.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_retire_second.jsp?aaz001="+aaz001;
            }
        }
        if(newTab.getId()=="tab7"){//单位缴费（财务）信息
            if(aaz001_old!=aaz001){
              odin.setSelectValue("aae140s","");
	          var grid4Store=odin.ext.getCmp("grid4").store;
	          grid4Store.removeAll();            	
            }           
            if(aaz001!=null&&aaz001!=""){
               getInsureType(aaz001,getInsureSuccess,null);
            }
        }
    }
    ///查询单位结算信息Ad10//////////
   function getOrgCollectInfo(){
     var aae140=document.all.aae140s.value;
	     if(document.all.aae140s_combo.value=="请您选择..."){
	        aae140="";
	     }
	     var aae002beg=document.all.aae002beg.value;
	     var aae002end=document.all.aae002end.value;
	     var ead136=document.all.ead136.value;
	     var aaz001=document.all.aaz001.value;
	     getOrgFundInfo(aaz001,aae140,aae002beg,aae002end,ead136,getFundSuccess,null);
    }
     ///单位结算明细//////////
  function getFundSuccess(response){
	    var ad10Store=odin.ext.getCmp("grid4").store;
	  	var ad10Data=new Array(response.data.length);
	  	for(var i=0;i<response.data.length;i++){
  			ad10Data[i]=new odin.ext.data.Record({});
  			ad10Data[i].data.ead001=response.data[i].ead001;
  			ad10Data[i].data.ead136=response.data[i].ead136;
  			ad10Data[i].data.aae002=response.data[i].aae002;
  			ad10Data[i].data.aaa121=response.data[i].aaa121;
  			ad10Data[i].data.aab033=response.data[i].aab033;
  			ad10Data[i].data.aae140=response.data[i].aae140;
  			ad10Data[i].data.eab024=response.data[i].eab024;
  			ad10Data[i].data.aab084=response.data[i].aab084;
  			ad10Data[i].data.ezd001=response.data[i].ezd001;
  			ad10Data[i].data.aae017=response.data[i].aae017;
  			ad10Data[i].data.aae020=response.data[i].aae020;
  			ad10Data[i].data.aae022=response.data[i].aae022;
  			ad10Data[i].data.aae024=response.data[i].aae024;
  			ad10Data[i].data.aae026=response.data[i].aae026;
  			ad10Data[i].data.aae028=response.data[i].aae028;
  			ad10Data[i].data.aae058=response.data[i].aae020+response.data[i].aae022+response.data[i].aae024+response.data[i].aae026+response.data[i].aae028;
          }      			
  		 ad10Store.removeAll();
  		 ad10Store.add(ad10Data);  		
  }
//////////////////////获取相应的财务应征明细////////////////////////////////////////
    function getOrgFundInfoByClick(grid,rowIndex,e){
    	var ead001=grid.store.data.itemAt(rowIndex).get("ead001");
    	var aaa121=grid.store.data.itemAt(rowIndex).get("aaa121");
    	if(ead001!=""){
    		window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/archivequery_getOrgAb10info.jsp?ead001="+ead001+"&aaa121="+aaa121,null,"help:no;status:no;dialogWidth:50;dialogHeight:28");
    	}
    }
  
    
    
    
    
    
    
    
    

