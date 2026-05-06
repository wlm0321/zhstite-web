var fileNameSim = "单位缴费(财务)信息";
var sheetNameSim ="单位缴费(财务)信息";
var querySQLSim = "";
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
  	LHsave(aaz001,"单位基本信息查询","1");
  	getAea001(aaz001,getAea001Succ,null);
  //getOrgAccInfo(eab001,getOrgAccInfoSuccess,null);
}
function getAea001Succ(response){
	document.all.eae001.value=response.data;
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}

function LHsave(aaz001,describe,biaozhi){
	document.all.aaz001_1.value = aaz001;
	document.all.describe.value = describe;
	document.all.biaozhi.value = biaozhi;
	odin.submit(CxlhForm,LHsaveSucc,null);
}	
function LHsaveSucc(){
}
function getInfoSuccess(response){
	
    document.all.aae006.value = response.data.aae006;
    document.all.aab030.value = response.data.aab030;
    
    document.all.djsj.value = response.data.djsj;
    document.all.clsj.value = response.data.clsj;
    document.all.cljg.value = response.data.cljg;
    
    document.all.jsrq.value = response.data.jsrq;
    document.all.clrq.value = response.data.clrq;
    document.all.clj.value = response.data.clj;
    
    if(response.data.eab029!=null&response.data.eab029!=''){//单位规模
	    var f7="aaa102 = "+response.data.eab029;
		odin.loadDataForSelectStore('eab029','EAB029',null,f7,true);
		odin.setSelectValue("eab029",response.data.eab029);
	}
	else{
		odin.setSelectValue("eab029","");
	}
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
    	var f8="aaa102 = '"+response.data.eab025+"'";
	    odin.loadDataForSelectStore('eab025','EAB025',null,f8,true);
	   
	    odin.setSelectValue("eab025",response.data.eab025);
	    
    }
	else
		odin.setSelectValue("eab025","");
	odin.reSetSelectData("eab025",'');
    if(response.data.aab022!=null&response.data.aab022!='')//所属行业（小）
	{
    	var f9="aaa102 = '"+response.data.aab022+"'";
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
	//document.all.eab042.value = response.data.eab042;
	//document.all.eab045.value = response.data.eab045;
	//document.all.eab015.value = response.data.eab015;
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
    /*
    var aae005=response.data.aae005.toString();//联系人电话
	var l=aae005.indexOf("-");
    if(l>-1)
    {
    	var l1=aae005.substring(0,l+1);
    	if(l1!=null&&l1!=''&&l1!='null')
    		document.all.aae005.value=l1;//区号
    	var l2=aae005.substring(l+1,aae005.length);
    	if(l2!=null&&l2!=''&&l2!='null')
    	{
    		l2=l2+l1;
    		document.all.aae005.value=l2;//联系人电话
    	}
    }
    else
    	document.all.aae005.value=aae005;
   */
    document.all.aae004.value = response.data.aae004;
    document.all.eac101.value = response.data.eac101;
    document.all.eac150.value = response.data.eac150;
    
    
     var ab04Store=odin.ext.getCmp("grid7").store;
     var ab04Data=new Array(response.data.ab04List.length);
  	 for(var i=0;i<response.data.ab04List.length;i++){
  			ab04Data[i]=new odin.ext.data.Record({});
  			ab04Data[i].data.eab042=response.data.ab04List[i].eab042;
  			ab04Data[i].data.eab045=response.data.ab04List[i].eab045;
  			ab04Data[i].data.eab015=response.data.ab04List[i].eab015;
  			ab04Data[i].data.aae030=todate(response.data.ab04List[i].aae030.time);
  			ab04Data[i].data.aae031=todate(response.data.ab04List[i].aae031.time);
  	 }  	
  	 ab04Store.removeAll();
     ab04Store.add(ab04Data);
    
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
    /*
    var eac153=response.data.eac153.toString();//法人电话
    var f=eac153.indexOf("-");
    if(f>-1)
    {
    	var f1=eac153.substring(0,f+1);
    	if(f1!=''&&f1!='null'&&f1!=null)
    		document.all.eac153.value=f1;//区号
    	var f2=eac153.substring(f+1,eac153.length);
    	if(f2!=''&&f2!='null'&&f2!=null)
    	{
    		f2=f2+f1;
    		document.all.eac153.value=f2;//法人电话
    	}
    }
    else
    	document.all.eac153.value=eac153;
    	*/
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
//////单位银行帐户信息///////////////
function getOrgAccInfoSuccess(response){
     var ae52Store=odin.ext.getCmp("grid6").store;
     var ae52Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ae52Data[i]=new odin.ext.data.Record({});
  			ae52Data[i].data.aaa082=response.data[i].aaa082;
  			ae52Data[i].data.aae009=response.data[i].aae009;
  			ae52Data[i].data.aae008=response.data[i].aae008;
  			ae52Data[i].data.aae010=response.data[i].aae010;
  			ae52Data[i].data.aaz311=response.data[i].aaz311;
  	 }  	
  	 ae52Store.removeAll();
     ae52Store.add(ae52Data);
}

function todate(date) {
	var d = new Date(parseInt(date));
	var mm = d.getMonth() + 1 ;
	mm =(mm <10?"0"+mm:mm);
	var dd = d.getDate() ;
	dd =(dd <10?"0"+dd:dd);
	var date = (d.getFullYear()) + "-" + mm + "-" +dd ;
	return date;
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
    /////根据险种信息查询职工花名册////
   function searchPerInfo(){
        var aae140=document.all.aae140.value;
        var aaz001=document.all.aaz001.value;
        var aac031=document.all.aac031.value;
        getPersonInfo(aae140,aaz001,aac031,getPersonInfoSuccess,null);
    }
    function getPersonInfoSuccess(response){
	    var personStore=odin.ext.getCmp("grid3").store;
  		var personData=new Array(response.data.personLst.length);
  		for(var i=0;i<response.data.personLst.length;i++){
  			personData[i]=new odin.ext.data.Record({});
  			personData[i].data.num=i+1;
  			personData[i].data.eac001=response.data.personLst[i].eac001; 
  			personData[i].data.aac001=response.data.personLst[i].aac001;
  			personData[i].data.aac003=response.data.personLst[i].aac003; 
  			personData[i].data.aae135=response.data.personLst[i].aae135; 
  			personData[i].data.aac007=response.data.personLst[i].aac007;
  			personData[i].data.aac008=response.data.personLst[i].aac008;
  			personData[i].data.aac031=response.data.personLst[i].aac031;
  			personData[i].data.aae180=response.data.personLst[i].aae180;
  			personData[i].data.aae041=response.data.personLst[i].aae041;
  			}
  		personStore.removeAll();
  		personStore.add(personData);  	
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
	     LHsave(aaz001,"单位参保信息查询","2");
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
         if(newTab.getId()=="tab3"){
            if(aaz001!=null&&aaz001!=""){
	            var grid6Store=odin.ext.getCmp("grid6").store;
	            grid6Store.removeAll();            	
            }  
            if(aaz001!=null&&aaz001!=""){
              getOrgAccInfo(aaz001,getOrgAccInfoSuccess,null);//帐户信息
              LHsave(aaz001,"单位帐号信息查询","2");
           }        
         }
         
         if(newTab.getId()=="tab4"){//变动信息   
            if(aaz001_old!=aaz001){
	            var grid2Store=odin.ext.getCmp("grid2").store;
	            grid2Store.removeAll();            	
            }             
            if(aaz001!=null&&aaz001!=""){
              getPersonChangeInfo(aaz001);
              getOrgArchiveQuery(aaz001,getOrgArchiveQuerySuccess,null);
              LHsave(aaz001,"单位变动信息查询","2");
              //getCollectAmountAlterInfo(aaz001,getCollectAmountAlterInfoSuccess,null,true,true);
            }
        } 
         if(newTab.getId()=="tab5"){//在职职工花名册   
            var aab001=document.all.aab001.value;
            var tablename="AC20";
            if(aab001!=null&&aab001!=""&&aaz001!=aaz001_old){
            	iframe.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_employee.jsp?aab001="+aab001+"&tablename="+tablename;
            	LHsave(aaz001,"单位在职职工查询","2");
            }
        }
         if(newTab.getId()=="tab6"){//双缴双保职工花名册   
            var aab001=document.all.aab001.value;
            var tablename="AC25";
            if(aab001!=null&&aab001!=""&&aaz001!=aaz001_old){
            	iframe2.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_employee.jsp?aab001="+aab001+"&tablename="+tablename;
            	LHsave(aaz001,"单位双缴双保职工查询","2");
            }
        }
         if(newTab.getId()=="tab11"){//退休人员名册        
            if(aaz001!=null&&aaz001!=""){
            	iframe1.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_retire.jsp?aaz001="+aaz001;
            	LHsave(aaz001,"单位退休人员查询","2");
            }
        }
        /*
        if(newTab.getId()=="tab6"){//退休人员名册
        	searchRetireInfo();
        }
        * */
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
        if(newTab.getId()=="tab8"){//单位缴费信息
        	Ext.getCmp('mygrid1').expand();
   			Ext.getCmp('mygrid2').collapse();//收缩
            if(aaz001!=null&&aaz001!=""){
              odin.setSelectValue("aae140two","");
	          var grid11Store=odin.ext.getCmp("grid11").store;
	          grid11Store.removeAll();            	
            }           
            if(aaz001!=null&&aaz001!=""){
	          var aae140=document.all.aae140two.value;
	          var aae078=document.all.aae078.value;
			  var aae002start=document.all.aae002start.value;
			  var aae002finish= document.all.aae002finish.value;
	          getInsureType(aaz001,getOrgFundInsureSuccess,null);
	          getOrgFundInfoOfYear(aaz001,aae140,aae002start,aae002finish,getOrgFundInfoOfYearSuccess,null);
	     	  //getOrgFundAb10Info(aaz001,aae140,aae002start,aae002finish,aae078,getOrgFundAb10InfoSuccess,null);
            }
        }
        if(newTab.getId()=="tab9"){//社保登记证年检信息
            if(aaz001!=null&&aaz001!=""){
	            var grid8Store=odin.ext.getCmp("grid8").store;
	            grid8Store.removeAll();            	
            }         
            if(aaz001!=null&&aaz001!=""){
             getInspectRegInfo(aaz001,getInspectRegInfoSuccess,failfun);
             LHsave(aaz001,"单位登记证信息查询","2");
            }
        }
         if(newTab.getId()=="tab10"){//待退休人员信息
            if(aaz001!=null&&aaz001!=""){
	            var grid9Store=odin.ext.getCmp("grid9").store;
	            grid9Store.removeAll();            	
            }         
            if(aaz001!=null&&aaz001!=""){
            	var querySQL1="select distinct a.eac001,a.aac001,a.aac003,a.aae135,a.aac007,b.aac031"+
					" from ac01 a ,ac20ac25 b"+
					" where b.aaz001="+aaz001+" and b.aac031 in ('1','2') and a.aac001=b.aac001 and" +
					"((Months_between(sysdate,sbp_public.To_Dates(to_char(a.aac006),'yyyymmdd')) > 660 and a.aac004 = '2')"+
					" or (Months_between(sysdate,sbp_public.To_Dates(to_char(a.aac006),'yyyymmdd')) > 720 and a.aac004 <> '2'))" ;	
				//alert(querySQL);
	 			odin.loadPageGridWithQueryParams("grid9",{querySQL:querySQL1,sqlType:"SQL"});
	 			LHsave(aaz001,"单位符合退休人员查询","2");	
             //getReadyToRetireInfo(aaz001,getReadyToRetireInfoSucc,failfun);
            
            }
        }
    }

	function getOrgFundInfoOfYearSuccess(response)
	{
		 var ab101Store=odin.ext.getCmp("grid101").store;
	  	 var ab101Data=new Array(response.data.length);
	  	 for(var i=0;i<response.data.length;i++){
  			ab101Data[i]=new odin.ext.data.Record({});
  			ab101Data[i].data.year=response.data[i].year;
		    ab101Data[i].data.aae140=response.data[i].aae140;
		    ab101Data[i].data.aae078=response.data[i].aae078;
          }      			
  		 ab101Store.removeAll();
  		 ab101Store.add(ab101Data);  	
	}

    function getInsureSuccess(response){
     odin.reSetSelectData('aae140s',response.data); 
    }
    function getOrgInsureSuccess(response){
     odin.reSetSelectData('aae140news',response.data); 
	 odin.setSelectValue('aae140news',response.data[0].key);
    }
    function getOrgFundInsureSuccess(response){
     odin.reSetSelectData('aae140two',response.data); 
    }
    /////退休险种//////////
   // function getRetireInsureSuccess(response){
   //  odin.reSetSelectData('aae140new',response.data); 
	// odin.setSelectValue('aae140new',response.data[0].key);
	 //var aae140=document.all.aae140_new.value;
   // }
    ////查询退休人员名单//////
    function searchRetireInfo(){
      var aaz001 = document.all.aaz001.value;
      var aae116 = document.all.aae116.value;
      var ym=parseInt(SysParam.sysdate.format("Ym"))+1;
      //alert(aaz001+"-"+aae116);
      var querySQL="select c.eac001,c.aac003,c.aae135,a.aae140,c.aac007,a.aic161,c.aac001,a.aae200,a.aae201, " +
	  "to_char(a.aic162,'yyyy-mm-dd') aic162, floor((a.aae200+a.aae201)/12)||'年'||mod((a.aae200+a.aae201),12)||'月' jfnx,decode(d.aae019,null,a.ekc008,d.aae019) aae019 " +
	  "from ic10 a,ac60 b,ac01 c, (select x.aac001,sum(x.aae019) aae019 from ac61 x,aa17 y " +
	  "where x.aaa036=y.aaa036 and y.eae003 in ('10','11','20') and x.aae041<="+ym+" and (x.aae042>="+ym+" or x.aae042 is null)  group by x.aac001  ) d " +
	  "where a.aac001=b.aac001 and a.aae140 in ('10','11','20') and b.eae003 in ('10','11','20') and a.aac001=c.aac001  and a.aac001=d.aac001(+) " +
	  "and b.aaz001="+aaz001;	
	  if(aae116!=null&&aae116!=''){
		 querySQL=querySQL+" and b.aae116='"+aae116+"'";
	}
		odin.loadPageGridWithQueryParams("grid5",{querySQL:querySQL,sqlType:"SQL"});
      //getRetireInfo(aaz001,aae116,getRetireInfoSuccess,null);
    }
    function getRetireInfoSuccess(response){
        var personStore=odin.ext.getCmp("grid5").store;
  		var personData=new Array(response.data.personLst.length);
  		for(var i=0;i<response.data.personLst.length;i++){
  			personData[i]=new odin.ext.data.Record({});
  			personData[i].data.id = i+1;
  			personData[i].data.eac001=response.data.personLst[i].eac001; 
  			personData[i].data.aac001=response.data.personLst[i].aac001;
  			personData[i].data.aac003=response.data.personLst[i].aac003; 
  			personData[i].data.aae135=response.data.personLst[i].aae135; 
  			personData[i].data.aae140=response.data.personLst[i].aae140; 
  			personData[i].data.aac007=response.data.personLst[i].aac007;
  			personData[i].data.aac008=response.data.personLst[i].aac008;
  			personData[i].data.aic161=response.data.personLst[i].aic161; 
  			personData[i].data.aic162=odin.Ajax.formatDate(response.data.personLst[i].aic162); 
  			personData[i].data.aae200=response.data.personLst[i].aae200; 
  			personData[i].data.aae201=response.data.personLst[i].aae201;
  			personData[i].data.jfnx=response.data.personLst[i].jfnx;
  			personData[i].data.aae019=response.data.personLst[i].aae019;   
  			//personData[i].data.aae180=response.data.personLst[i].aae180;
  			//personData[i].data.aae041=response.data.personLst[i].aae041;
  			}
  		personStore.removeAll();
  		personStore.add(personData);  	
    }
     /////待退休人员信息///////////
    function getReadyToRetireInfoSucc(response){
    	alert(response.data.personLst.length);
     var personStore=odin.ext.getCmp("grid9").store;
  		var personData=new Array(response.data.personLst.length);
  		for(var i=0;i<response.data.personLst.length;i++){
  			personData[i]=new odin.ext.data.Record({});
  			personData[i].data.eac001=response.data.personLst[i].eac001; 
  			personData[i].data.aac001=response.data.personLst[i].aac001;
  			personData[i].data.aac003=response.data.personLst[i].aac003; 
  			personData[i].data.aae135=response.data.personLst[i].aae135; 
  			personData[i].data.aac007=response.data.personLst[i].aac007;
  			//personData[i].data.aae180=response.data.personLst[i].aae180;
  			personData[i].data.aac031=response.data.personLst[i].aac031;
  			}
  		personStore.removeAll();
  		personStore.add(personData);  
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
    
    /////跳转到养老综合查询////////////////
    /*
    function getRetPeInfo(grid,rowIndex,e){
    	var aac001=grid.store.data.itemAt(rowIndex).get("aac001");
    	var aae140=grid.store.data.itemAt(rowIndex).get("aae140");
    	if(aae140 == "11"){
    		odin.loadPageInTab("3015adb2dd32479b2fb931fe1af105ea","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_GOV&aac001="+aac001+"",true,"");
    	}else{
    		odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_CORP&aac001="+aac001+"",true,"");
    	}
    }
    */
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
	     querySQLSim="select a.aae002 业务期,"+  //a.ead001 财务应征应付ID,
	     			 "sbp_public.f_get_codeview('AAA121',a.aaa121) 业务类型,"+
	     			 "sbp_public.f_get_codeview('AAB033',a.aab033) 征收方式,"+
	     			 "sbp_public.f_get_codeview('AAE140',a.aae140) 险种类型,"+
	     			 "sbp_public.f_get_codeview('EZD001',a.ezd001) 特殊标志,"+
	     			 "a.aae020 "+ //a.aab084 个人缴费基数总额,a.eab024 单位缴费基数总额,
	     			 "单位应缴金额,a.aae022 个人应缴金额,a.aae024 财政拨款金额,a.aae026 "+
	     			 "个人账户应缴统筹金额,a.aae020+a.aae022+a.aae024+a.aae026+a.aae028 应缴总金额,"+ //a.aae028 其他缴纳金额,
	     			 "sbp_public.f_get_codeview('EAD136',a.ead136) 足额到账标志,"+
	     			 "sbp_public.f_get_codeview('AAE017',a.aae017) 核销标志 "+
	     			 "from ad10 a where a.aaz001="+aaz001;
	     if(aae140){
	     	querySQLSim=querySQLSim+" and a.aae140='"+aae140+"'";
	     }
	     if(aae002beg){
	     	querySQLSim=querySQLSim+" and a.aae002>="+aae002beg+"";
	     }
	     if(aae002end){
	     	querySQLSim=querySQLSim+" and a.aae002<="+aae002end+"";
	     }
	     if(ead136){
	     	querySQLSim=querySQLSim+" and a.ead136='"+ead136+"'";
	     }
	     querySQLSim=querySQLSim+" order by a.aae002,a.aae140,a.ezd001 desc";
	     LHsave(aaz001,"单位单位缴费(财务)信息查询","2");
    }
    
    
        ////获取单位缴费信息//////
    function getOrgFundCollectInfo(){
   
   		Ext.getCmp('mygrid1').collapse();//收缩
   	    Ext.getCmp('mygrid2').expand();
        var aae140=document.all.aae140two.value;
           if(document.all.aae140two.value=="请您选择..."){
	        aae140="";
	     }
	     var aae002start=document.all.aae002start.value;
	     var aae002finish= document.all.aae002finish.value;
	     var aae078=document.all.aae078.value;
	     var aaz001=document.all.aaz001.value;
	     if(aaz001==null||aaz001=='')
	     {
		     alert('请先选择一个单位');
		     return false;
	     }
	     //getOrgFundInfoOfYear(aaz001,aae140,aae002start,aae002finish,getOrgFundInfoOfYearSuccess,null);
	     getOrgFundAb10Info(aaz001,aae140,aae002start,aae002finish,aae078,getOrgFundAb10InfoSuccess,null);
	     LHsave(aaz001,"单位单位缴费信息查询","2");
    }
   function getOrgFundAb10InfoSuccess(response){
         var ab10Store=odin.ext.getCmp("grid11").store;
	  	 var ab10Data=new Array(response.data.length);
	  	 for(var i=0;i<response.data.length;i++){
  			ab10Data[i]=new odin.ext.data.Record({});
  			ab10Data[i].data.year=response.data[i].aae002.toString().substr(0,4);
		    ab10Data[i].data.eaz058=response.data[i].eaz058;
		    ab10Data[i].data.eaz035=response.data[i].eaz035;
		    ab10Data[i].data.aaa121=response.data[i].aaa121;
		    ab10Data[i].data.aaz001=response.data[i].aaz001;
		    ab10Data[i].data.aae140=response.data[i].aae140;
		    ab10Data[i].data.aae002=response.data[i].aae002;
			ab10Data[i].data.aab033=response.data[i].aab033;
			ab10Data[i].data.aab119=response.data[i].aab119;
			ab10Data[i].data.aae020=response.data[i].aae020;
			ab10Data[i].data.aae021=response.data[i].aae021;
			ab10Data[i].data.aab121=response.data[i].aab121;
			ab10Data[i].data.aae022=response.data[i].aae022;
			ab10Data[i].data.aae023=response.data[i].aae023;
			ab10Data[i].data.aab120=response.data[i].aab120;
			ab10Data[i].data.aae024=response.data[i].aae024;
			ab10Data[i].data.aae025=response.data[i].aae025;
			ab10Data[i].data.aae026=response.data[i].aae026;
			ab10Data[i].data.aae027=response.data[i].aae027;
			ab10Data[i].data.aae028=response.data[i].aae028;
			ab10Data[i].data.aae029=response.data[i].aae029;
		    ab10Data[i].data.aae078=response.data[i].aae078;
		    ab10Data[i].data.aae079=response.data[i].aae079;
		    ab10Data[i].data.aae017=response.data[i].aae017;
			ab10Data[i].data.ezd001=response.data[i].ezd001;
		    ab10Data[i].data.ead001=response.data[i].ead001;
			ab10Data[i].data.aae011=response.data[i].aae011;
			ab10Data[i].data.aae036=response.data[i].aae036;
			ab10Data[i].data.aae058=response.data[i].aae020+response.data[i].aae022+response.data[i].aae024+response.data[i].aae026+response.data[i].aae028;	
          }      			
  		 ab10Store.removeAll();
  		 ab10Store.add(ab10Data);  	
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
     //////////////////////获取相应的年度单位缴费信息////////////////////////////////////////
    function getOrgFundInfoByClick1(grid,rowIndex,e){
    	var data=grid.store.data;
    	var aaz001=document.all.aaz001.value;
    	var aae140=data.itemAt(rowIndex).get("aae140");
    	var year=data.itemAt(rowIndex).get("year");
    	var aae002start=year+"01";
    	var aae002finish=year+"12";
    	var aae078=document.all.aae078.value;
    	getOrgFundAb10Info(aaz001,aae140,aae002start,aae002finish,aae078,getOrgFundAb10InfoSuccess,null);
    }
    //////////////////////获取相应的年度个人缴费明细////////////////////////////////////////
    function getOrgFundInfoByClick2(grid,rowIndex,e){
    	var eaz058=grid.store.data.itemAt(rowIndex).get("eaz058");
    	var ead001=grid.store.data.itemAt(rowIndex).get("ead001");
    	var aab001=document.all.aab001.value;
    	if((ead001!="null"&&ead001!="")||(eaz058!="null"&&eaz058!="")){
    		window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/archivequery_orgcollectinfo.jsp?ead001="+ead001+"&eaz058="+eaz058+"&aab001="+aab001,null,"help:no;status:no;dialogWidth:50;dialogHeight:28");
    	}
    }
    ////////////////////获取社保登记证年检信息回调成功////////////////////////////////
    function getInspectRegInfoSuccess(response){
        var InspectRegStore=odin.ext.getCmp("grid8").store;
  		var InspectRegData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			InspectRegData[i]=new odin.ext.data.Record({});
  			InspectRegData[i].data.aae001=response.data[i].aae001; 
  			InspectRegData[i].data.aaz306=response.data[i].aaz306;
  			InspectRegData[i].data.aab341=response.data[i].aab341;
  			InspectRegData[i].data.aae011=response.data[i].aae011;
  			if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
  			   InspectRegData[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
  			}
  			InspectRegData[i].data.aae013=response.data[i].aae013;
  
  		}
  		InspectRegStore.removeAll();
  		InspectRegStore.add(InspectRegData);     	
    }
    //////////////////////回调失败//////////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    }
    //////////////////盘片导出////////////////////////////
    function excelOrgEmployee(){
        expExcel("grid3");
    }
    function excelOrgRetireEmployee(){
        expExcel("grid5");
    }
    ////////////////////获取单位增减人数//////////////////////////////
    function getPersonChangeInfo(aaz001){
    	getOrgPersonChangeInfo(aaz001,"count",getOrgPersonChangeInfoSuccess,null,true,true);
    }
    function getOrgPersonChangeInfoSuccess(response){
    	document.all.addAllPerson.value=response.data.orgPersonChangePara.addAllPerson;
    	document.all.addPerson.value=response.data.orgPersonChangePara.addPerson;
    	document.all.reduceAllPerson.value=response.data.orgPersonChangePara.reduceAllPerson;
    	document.all.reducePerson.value=response.data.orgPersonChangePara.reducePerson;
    	document.all.switchPerson.value=response.data.orgPersonChangePara.switchPerson;
    	document.all.addInjury.value=response.data.orgPersonChangePara.addInjury;
    	document.all.reduceInjury.value=response.data.orgPersonChangePara.reduceInjury;
    }
    function openAddPersonWindow(){
    	var aaz001=document.all.aaz001.value;
    	var aab001=document.all.aab001.value;
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/personadd.jsp?aaz001="+aaz001+"&aab001="+aab001,"help:no;status:no;dialogWidth:50px;dialogHeight:30px;");
    	if(rs!=null&&rs!=""){
		    var tabs=top.main.tabs;
		    var aid="4028c7be16f518780116f51fe87f0006";  	   
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}    		
    		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+rs+"",false,"");
    	}
    }
    function openReducePersonWindow(){
    	var aaz001=document.all.aaz001.value;
    	var aab001=document.all.aab001.value;
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/personreduce.jsp?aaz001="+aaz001+"&aab001="+aab001,"help:no;status:no;dialogWidth:20;dialogHeight:10");
    	if(rs!=null&&rs!=""){
		    var tabs=top.main.tabs;
		    var aid="4028c7be16f518780116f51fe87f0006";  	   
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}    		
    		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+rs+"",false,"");
    	}    	
    }
    function openSwitchPersonWindow(){
    	var aaz001=document.all.aaz001.value;
    	var aab001=document.all.aab001.value;
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/personswitch.jsp?aaz001="+aaz001+"&aab001="+aab001,"help:no;status:no;dialogWidth:20;dialogHeight:10");
    	if(rs!=null&&rs!=""){
		    var tabs=top.main.tabs;
		    var aid="4028c7be16f518780116f51fe87f0006";  	   
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}    		
    		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+rs+"",false,"");
    	}    	
    }
    
    function openAddInjuryWindow(){
    	var aaz001=document.all.aaz001.value;
    	var aab001=document.all.aab001.value;
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/injureadd.jsp?aaz001="+aaz001+"&aab001="+aab001,"help:no;status:no;dialogWidth:20;dialogHeight:10");
    	if(rs!=null&&rs!=""){
		    var tabs=top.main.tabs;
		    var aid="4028c7be16f518780116f51fe87f0006";  	   
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}    		
    		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+rs+"",false,"");
    	}    	
    }
    
    function openReduceInjuryWindow(){
    	var aaz001=document.all.aaz001.value;
    	var aab001=document.all.aab001.value;
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/injurereduce.jsp?aaz001="+aaz001+"&aab001="+aab001,"help:no;status:no;dialogWidth:20;dialogHeight:10");
    	if(rs!=null&&rs!=""){
		    var tabs=top.main.tabs;
		    var aid="4028c7be16f518780116f51fe87f0006";  	   
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}    		
    		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+rs+"",false,"");
    	}    	
    }
    /////////////////////核定人数变更//////////////////////////////
    function getCollectAmountAlterInfoSuccess(response){
        var grid10Store=odin.ext.getCmp("grid10").store;
  		var grid10Data=new Array(response.data.amountLst.length);
  		for(var i=0;i<response.data.amountLst.length;i++){
  			grid10Data[i]=new odin.ext.data.Record({});
  			grid10Data[i].data.eaz071=response.data.amountLst[i].eaz071; 
  			grid10Data[i].data.aaz308=response.data.amountLst[i].aaz308;
  			var date=Date.parseDate(""+response.data.amountLst[i].aae035,'Ymd');
	  	    time=date.format('Y-m-d'); 
            grid10Data[i].data.aae035=time;
  		}
  		grid10Store.removeAll();
  		grid10Store.add(grid10Data);        	
    }
    
    function getCollectAmountAlterInfo2(grid,rowIndex,e){
        var aaz308=grid.store.data.itemAt(rowIndex).get("aaz308");
        showCollectAmountAlterInfo(aaz308);
    }
    
    function showCollectAmountAlterInfo(aaz308){
    	var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/collectamountalterinfo.jsp?",aaz308,"help:no;status:no;dialogWidth:18;dialogHeight:16");     	
    }
     
	//////////////////变动信息超连接//////////////////////////
	function changeToRetire(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
       var aae140=record.data.aae140;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow1("+aac001+","+aae140+");'>"+value+"</a>";
	   }   
	}
	///////////////////打开养老人员综合查询////////////////////////////// 
	function openWindow1(aac001,aae140){
    	if(aae140 == "11"){
    		odin.loadPageInTab("3015adb2dd32479b2fb931fe1af105ea","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_GOV&aac001="+aac001+"",true,"");
    	}else{
    		odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_CORP&aac001="+aac001+"",true,"");
    	}
	}
    
    ////////////////////////跳转到人员综合查询/////////////
    function turnToPersonQuery(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow2("+aac001+");'>"+value+"</a>";
	   }   
    }
    function openWindow2(aac001){
    	//alert(aac001);
	    var tabs=top.main.tabs;
	    var aid="4028c7be16f518780116f51fe87f0006";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}		
			odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
    }
    
    function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	/*
    var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
	var aae140=null;
 	var ezd001=null;
 	var aac031=null;
	function exportPerson()
	{
		var aaz001=document.all.aaz001.value;
		var aab004=document.all.aab004.value;
		var aab001=document.all.aab001.value;
     	
     	fileNameSim="("+aab001+")";
     	sheetNameSim="("+aab001+")";
     	if(aaz001!=null&&aaz001!='')
     	{
	     	querySQLSim="select distinct b.aac003 "+'"人员姓名",'+"b.eac001 "+'"社保编码",'+"b.aae135 "+'"身份证",'+"c.aac033 "+'"首次参保年月"'+
	     				",b.aac007 "+'"参加工作日期",'+"SBP_Public.f_Get_CodeView('AAC008',c.aac008) "+'"参保状态",'+
  						"SBP_Public.f_Get_CodeView('EZD001',a.ezd001) "+'"特殊标志",'+"a.aic020 "+'"缴费基数" '+
						"from ac20ac25 a,ac01 b,ac02 c"+
						"where a.aac001=b.aac001 and a.aaz159=c.aaz159 and c.aac008='1' and c.eac070='0' and a.aaz001="+aaz001;
			if(aae140!=null&&aae140!='')
				querySQLSim+=" and a.aae140='"+aae140+"'";
			if(ezd001!=null&&ezd001!='')
				querySQLSim+=" and a.ezd001='"+ezd001+"'";
			if(aac031!=null&&aac031!='')
				querySQLSim+=" and a.aac031='"+aac031+"'";
			querySQLSim+=" order by b.eac001 asc";
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else
 		{
 			alert('请先选择单位');
 			return false;
 		}
	}
    */
    
    function expPersonInfo(){
    	var grid=Ext.getCmp("grid4").store;
		if(grid.data==null||grid.data.length<=0){
			alert("没有可导出的数据！");
			return false;
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
    }
    

