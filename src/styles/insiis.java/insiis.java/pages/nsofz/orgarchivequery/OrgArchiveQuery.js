var aaz001_old;
var aaz001;
function getOrgInfo(response){
  var eab001=response.data.eab001;
  var aaz001=response.data.aaz001;
  document.all.aaz001.value=aaz001;
  if(aaz001_old==null||aaz001_old==""){
  	 aaz001_old=aaz001;
  }
  
  findOrgInfo(eab001,getInfoSuccess,null);
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}
function getInfoSuccess(response){
    document.all.aae044.value=response.data.aae044;
	document.all.aab030.value=response.data.aab030;
	document.all.aae006.value=response.data.aae006;
	odin.setSelectValue("aab006",response.data.aab006);//执照种类
	odin.setSelectValue("aab019",response.data.aab019);
	odin.setSelectValue("aab020",response.data.aab020);
	odin.setSelectValue("aab023",response.data.aab023);//主管部门
	document.all.aae007.value=response.data.aae007;
	document.all.aae053.value=response.data.aae053;
	odin.setSelectValue("aab021",response.data.aab021);
	document.all.aab007.value=response.data.aab007;
    document.all.aae045.value=response.data.aae045;//法人姓名
	var data=response.data.aab008.toString();
	if(response.data.aab008==""){
	   document.all.aab008.value="";
	}else{
	document.all.aab008.value=data.substring(0,4)+"-"+data.substring(4,6)+"-"+data.substring(6,8);
	}
    odin.setSelectValue("aaa148",response.data.aaa148);
	odin.setSelectValue("aaa149",response.data.aaa149);
	odin.setSelectValue("aab022",response.data.aab022);
	odin.setSelectValue("eab014",response.data.eab014);
    document.all.aae005_zhuan.value=response.data.aae005_zhuan;
    document.all.eaz072.value=response.data.eaz072;
    odin.setSelectValue("eab009",response.data.eab009);	//乡镇
    document.all.aae004_zhuan.value=response.data.aae004_zhuan;
	document.all.aae046.value=response.data.aae046;//身份证
	document.all.aae005_faren.value=response.data.aae005_faren;//电话
    odin.setSelectValue("aae048",response.data.aae048);//批准部门
	document.all.aae051.value=response.data.aae051;//批准部门
	var day1=response.data.aae049.toString();//批准日期
	if(response.data.aae049=="")
	{
	   document.all.aae049.value="";
	}else{
     document.all.aae049.value=day1.substring(0,4)+"-"+day1.substring(4,6)+"-"+day1.substring(6,8);
	}	
	document.all.aae051.value=response.data.aae051;
	var day2=response.data.aae047.toString();//成立日期
	if(response.data.aae047==""){
	    document.all.aae047.value="";
	}else{
	document.all.aae047.value=day2.substring(0,4)+"-"+day2.substring(4,6)+"-"+day2.substring(6,8);
	}
	document.all.aae013.value=response.data.aae013;
	if(response.data.aab454!=""){
		odin.setSelectValue("aab454",response.data.aab454);
	}	
	 odin.setSelectValue("eab010",response.data.eab010); 
	 document.all.eab001_zu.value=response.data.eab001_zu;
	 document.all.aae044_zu.value=response.data.aae044_zu;
}
       ////////////////////tab触发事件///////////////////////////
    function beforeTabChange(tabPanel,newTab,currentTab){
           var aaz001=document.all.aaz001.value;
           if(aaz001_old!=aaz001){
	            var grid1Store=Ext.getCmp("grid1").store;
	            grid1Store.removeAll();            	
           }
           if(newTab.getId()=="tab2"){//险种信息
            if(aaz001!=null&&aaz001!=""){
                getAb02Info(aaz001,getInsureInfoSuccess,null);
            }
         } 
         if(newTab.getId()=="tab3"){//在职职工
         	    if(aaz001!=null&&aaz001!=""){
            	iframe.location.href=contextPath+"/pages/organizationmgmt/archivequery/archivequery_employee.jsp?aaz001="+aaz001;
            }
         }
         if(newTab.getId()=="tab5"){//单位缴费信息
            if(aaz001_old!=aaz001){
              odin.setSelectValue("aae140two","");
	          var grid3Store=Ext.getCmp("grid3").store;
	          grid3Store.removeAll();            	
            }           
            if(aaz001!=null&&aaz001!=""){
               getInsureType(aaz001,getOrgFundInsureSuccess,null);
            }
         }
    }
    
////////////////////险种信息////////////////
function getInsureInfoSuccess(response){
	    var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array(response.data.length);
  		var aaz001=document.all.aaz001.value; 
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].eaa018=="1")			     
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab453=response.data[i].aab453;
  			ab02Data[i].data.aab051=response.data[i].aab051;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.eab023=response.data[i].eab023;
  			ab02Data[i].data.eab015=response.data[i].eab015;
          }      			
  		 ab02Store.removeAll();
  		 ab02Store.add(ab02Data);  		
  }
  /**
   * 单位参保险种
   * @param {} response
   */
 function getOrgFundInsureSuccess(response){
     odin.reSetSelectData('aae140two',response.data); 
    }   
        ////获取单位缴费信息//////
    function getOrgFundCollectInfo(){
       var aae140=document.all.aae140two.value;
           if(document.all.aae140two_combo.value=="请您选择..."){
	        aae140="";
	     }
	     var aae002start=document.all.aae002start.value;
	     var aae002finish= document.all.aae002finish.value;
	     var aae078=document.all.aae078.value;
	     var aaz001=document.all.aaz001.value;
	     getOrgFundAb10Info(aaz001,aae140,aae002start,aae002finish,aae078,getOrgFundAb10InfoSuccess,null);
    }
   function   getOrgFundAb10InfoSuccess(response){
         var ab10Store=Ext.getCmp("grid3").store;
	  	 var ab10Data=new Array(response.data.length);
	  	 for(var i=0;i<response.data.length;i++){
  			ab10Data[i]=new Ext.data.Record({});
  			ab10Data[i].data.year=response.data[i].year;
  			ab10Data[i].data.aae002=response.data[i].aae002;
  			ab10Data[i].data.aaa121=response.data[i].aaa121;
  			ab10Data[i].data.aae140=response.data[i].aae140;
  			ab10Data[i].data.aae078=response.data[i].aae078;
  			ab10Data[i].data.eaz058=response.data[i].eaz058;
  			ab10Data[i].data.aab033=response.data[i].aab033;
  			ab10Data[i].data.aab084=response.data[i].aab084;
  			ab10Data[i].data.aab119=response.data[i].aab119;
  			ab10Data[i].data.aae020=response.data[i].aae020;
  			ab10Data[i].data.aae022=response.data[i].aae022;
  			ab10Data[i].data.aae024=response.data[i].aae024; 		
          }      			
  		 ab10Store.removeAll();
  		 ab10Store.add(ab10Data);  		
    }
        //////////////////盘片导出////////////////////////////
    function excelOrgRetireEmployee(){
        expExcel("grid2");
    }
     /////下拉框中的险种信息////
    function  getInsureSuccess(response){ 
	   odin.reSetSelectData('aae140',response.data); 
	   odin.setSelectValue('aae140',response.data[0].key);
	   var aae140=document.all.aae140.value;  
	 }
    /////根据险种信息查询职工花名册////
   function searchPerInfo(){
        var aae140=document.all.aae140.value;
        var aaz001=document.all.aaz001.value;
        var aac031=document.all.aac031.value;
        getPersonInfo(aae140,aaz001,aac031,getPersonInfoSuccess,null);
    }
    function getPersonInfoSuccess(response){
	    var personStore=Ext.getCmp("grid3").store;
  		var personData=new Array(response.data.personLst.length);
  		for(var i=0;i<response.data.personLst.length;i++){
  			personData[i]=new Ext.data.Record({});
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
	 ////查询退休人员名单//////
    function searchRetireInfo(){
      var aaz001 = document.all.aaz001.value;
      var aae116 = document.all.aae116.value;
      getRetireInfo(aaz001,aae116,getRetireInfoSuccess,null);
    }
    function getRetireInfoSuccess(response){
        var personStore=Ext.getCmp("grid5").store;
  		var personData=new Array(response.data.personLst.length);
  		for(var i=0;i<response.data.personLst.length;i++){
  			personData[i]=new Ext.data.Record({});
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
  			}
  		personStore.removeAll();
  		personStore.add(personData);  	
    }
        ////////////////////////跳转到人员综合查询/////////////
    function getPersonQuery(grid,rowIndex,e){
       var aac001=grid.store.data.itemAt(rowIndex).get("aac001");
       odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",true,"");
    }

