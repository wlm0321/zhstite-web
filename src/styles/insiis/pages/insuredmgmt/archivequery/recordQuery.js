var aac001
function getPersonnelPropertys(response){
   aac001=response.aac001;
 if(aac001!=""){
   getPersonJbInfo(aac001,findPersonJbInfoSuccess,null);   
   getPersonnelShuXing(aac001,findPersonInfoSuccess,null);
   document.all.aac001.value=response.aac001;
 	document.all.currentInsure.checked=true;
 	 CurrentInsure();
        
 }else{
 	alert("查找错误！");
 }
 
}
	
		function findPersonJbInfoSuccess(response){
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
	 		document.all.aab401.value=response.data.aab401;
	 		document.all.aae005.value=response.data.aae005;
	 		document.all.eac101.value=response.data.eac101;
	 		document.all.aae007.value=response.data.aae007;
	 		document.all.aae159.value=response.data.aae159;
	 		document.all.aae006.value=response.data.aae006;
	 		document.all.aae013.value=response.data.aae013; 
	}
	
  function findPersonInfoSuccess(response){   
  	odin.setSelectValue('eac145',response.data.eac145) ;
  	odin.setSelectValue('eac125',response.data.eac125) ;
  	odin.setSelectValue('eac146',response.data.eac146) ;
  	odin.setSelectValue('eac147',response.data.eac147) ;
  	odin.setSelectValue('eac148',response.data.eac148) ;
  	odin.setSelectValue('aac019',response.data.aac019) ;
  	document.all.eac065.value=response.data.eac065;
  	odin.setSelectValue('akc021',response.data.akc021) ;
	odin.setSelectValue('aaa152',response.data.aaa152) ;
	document.all.aac022.value=response.data.aac022;
	odin.setSelectValue('eac144',response.data.eac144) ;
	odin.setSelectValue('eac075',response.data.eac075) ;
	odin.setSelectValue('eac089',response.data.eac089) ;
	odin.setSelectValue('eac077',response.data.eac077) ;
	odin.setSelectValue('eac078',response.data.eac078) ;
	odin.setSelectValue('eac085',response.data.eac085) ;
	
	alert(response.data.aaa154);
	odin.setSelectValue('aaa154',response.data.aaa154);
  //荣誉年月
  		alert(response.data.aac054);
		var time11=response.data.aac054;
		var time13=Date.parseDate(time11,'Ym');
		var time14=time13.format('Y-m');
		if(time14==null){
   			document.all.aac054_str.value=time14;
 		}else{
   		    document.all.aac054_str.value=time14;
 		}
  	
//  	   if(response.data.eac145==''){
//		var a="0";
//		odin.setSelectValue('eac145',a);
//	}else{
//		odin.setSelectValue('eac145',response.data.eac145) ;
//	}
//  	  if(response.data.eac125==''){
//		var a="0";
//		odin.setSelectValue('eac125',a);
//	}else{
//		odin.setSelectValue('eac125',response.data.eac125) ;
//	}
//  	   if(response.data.eac146==''){
//		var a="0";
//		odin.setSelectValue('eac146',a);
//	}else{
//		odin.setSelectValue('eac146',response.data.eac146) ;
//	}
//  	   if(response.data.eac147==''){
//		var a="0";
//		odin.setSelectValue('eac147',a);
//	}else{
//		odin.setSelectValue('eac147',response.data.eac147) ;
//	}
//	if(response.data.aaa154==''){
//		var a="000";
//		odin.setSelectValue('aaa154',a);
//	}else{
//		odin.setSelectValue('aaa154',response.data.aaa154) ;
//	}
//	//荣誉年月
//		var time11=response.data.aac054;
//		var time13=Date.parseDate(time11,'Ym');
//		var time14=time13.format('Y-m');
//		if(time14==""){
//   			document.all.aac054_str.value="";
// 		}else{
//   		    document.all.aac054_str.value=time14;
// 		}
// 		if(response.data.eac148==''){
//		var a="0";
//		odin.setSelectValue('eac148',a);
//	}else{
//		odin.setSelectValue('eac148',response.data.eac148) ;
//	}
//		if(response.data.aac019==''){
//		var a="0";
//		odin.setSelectValue('aac019',a);
//	}else{
//		odin.setSelectValue('aac019',response.data.aac019) ;
//	}
//	document.all.eac065.value=response.data.eac065;	
//	
//	
//	alert(response.data.akc021);
//	if(response.data.akc021==''){
//		a="";
//		odin.setSelectValue('akc021',a);
//	}else{
//		odin.setSelectValue('akc021',response.data.akc021) ;
//	}
//	if(response.data.aaa152==''){
//		var a="00";
//		odin.setSelectValue('aaa152',a);
//	}else{
//		odin.setSelectValue('aaa152',response.data.aaa152) ;
//	}
//	document.all.aac022.value=response.data.aac022;
//	if(response.data.aac013==''){
//		var a="";
//		odin.setSelectValue('aac013',a);
//	}else{
//		odin.setSelectValue('aac013',response.data.aac013) ;
//	}
//	if(response.data.eac075==''){
//		var a="0";
//		odin.setSelectValue('eac075',a);
//	}else{
//		odin.setSelectValue('eac075',response.data.eac075) ;
//	}
//	if(response.data.eac089==''){
//		var a="0";
//		odin.setSelectValue('eac089',a);
//	}else{
//		odin.setSelectValue('eac089',response.data.eac089) ;
//	}
//		if(response.data.eac077==''){
//		var a="0";
//		odin.setSelectValue('eac077',a);
//	}else{
//		odin.setSelectValue('eac077',response.data.eac077) ;
//	}
//	if(response.data.eac078==''){
//		var a="0";
//		odin.setSelectValue('eac078',a);
//	}else{
//		odin.setSelectValue('eac078',response.data.eac078) ;
//	}
//	if(response.data.aac085==''){
//		var a="0";
//		odin.setSelectValue('aac085',a);
//	}else{
//		odin.setSelectValue('aac085',response.data.aac085) ;
//	}
//	if(response.data.eac144==''){
//		var a="0";
//		odin.setSelectValue('eac144',a);
//	}else{
//		odin.setSelectValue('eac144',response.data.eac144) ;
//	}
 		
}




  	//////////////得到人员正在参保的险种//////////////
  	function getPersonnelInsuranceInfoSuccess(response){
  
  		var addStore = Ext.getCmp('grid1').store;
  			addStore.removeAll();
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.aae140 = response.data[i].aae140;
				var date1=response.data[i].aae030.toString();
				var date2=Date.parseDate(date1,'Ymd');
				addData[i].data.aae030=date2.format('Y-m-d');
				addData[i].data.aic001=response.data[i].aic001;
				var date11=response.data[i].aac033.toString();
				var date21=Date.parseDate(date11,'Ymd');
				addData[i].data.aac033=date21.format('Y-m-d');
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				var date12=response.data[i].aab050.toString();
				var date22=Date.parseDate(date12,'Ymd');
				addData[i].data.aab050=date22.format('Y-m-d');
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				var ezd0011=response.data[i].ezd001;	
				if(ezd0011==''){
					addData[i].data.ezd001="00";
				}else{
					addData[i].data.ezd001 = ezd0011;
				}
				addData[i].data.eac066=response.data[i].eac066;
				addData[i].data.aac013=response.data[i].aac013;
				addData[i].data.aic020=response.data[i].aic020;
				addData[i].data.aac031=response.data[i].aac031;
				addData[i].data.aae003=response.data[i].aae003
				
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}
  	}
  	

 ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function change(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//变动信息
                getPeopleArchiveQuery(aac001,getPeopleArchiveQuerySuccess,getPeopleArchiveQueryFail);
                tab2Clicked=true;
                aac001_old=aac001;
        }                          
	}


     ////////////////////人员变动信息/////////////////////////
  	 function getPeopleArchiveQuerySuccess(response){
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
	
	////////////////回调失败////////////
     function  getPeopleArchiveQueryFail(response){
        odin.showErrorMessage(response);
     }
     
//////////////////获取业务的操作日志////////////////////////////
	function getChangeInfo(grid,rowIndex,e){
        var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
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

	

 ////////////////////当前参保缴费情况////////////////////  
	function CurrentInsure(){
        var currentInsure=document.all.currentInsure.checked;
        if(currentInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=true;
        	document.all.allInsure.checked=false;
        } 
         getPeopleInsuranceInfo(aac001,"","currentInsure",getPersonnelInsuranceInfoSuccess,null);                 	 
	}



		////////////////////当前参保险种的历史变动信息////////////////////////////////
	function CurrentAndHistoryInsure(){
        var currentAndHistoryInsure=document.all.currentAndHistoryInsure.checked;
        if(currentAndHistoryInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=true;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPeopleInsuranceInfo(aac001,"","currentAndHistoryInsure",getPersonnelInsuranceInfoSuccess,null);				
	}
	
	
	
		///////////////////////退休险种情况//////////////////////
	function RetireInsure(){
        var retireInsure=document.all.retireInsure.checked;
        if(retireInsure==true){
        	document.all.retireInsure.checked=true;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPeopleInsuranceInfo(aac001,"","retireInsure",getPersonnelInsuranceInfoSuccess,null);		
	}
	
	

//////////////////////////全部//////////////////////////////////// 
	function AllInsure(){
		var allInsure=document.all.allInsure.checked;
        if(allInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=true;
        }  
        getPeopleInsuranceInfo(aac001,"","allInsure",getPersonnelInsuranceInfoSuccess,null);			
	} 




function query(){}
function clear(){
	odin.reset();
}
function compute(){}
function save(){}


