
var fileNameSim = "人员缴费信息导出";
	var sheetNameSim ="人员缴费信息导出";
    var querySQLSim = "";
     




function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
var aac001;
function getPersonnelPropertys(record){
	document.all.aac001.value=record.aac001;
	aac001=document.all.aac001.value;
}
var aac008='1';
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
	
		function getInsureCollectInfoSuccess(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array();
  		var j=0;
  		var bzdzh = document.all.bzdzh.value;
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			if(response.data.ac43Lst[i].aae058==0||response.data.ac43Lst[i].aae058==null){
  				continue;
  			}
  			
  			collectData[j]=new Ext.data.Record({});
            collectData[j].data.year=response.data.ac43Lst[i].year;
            collectData[j].data.aae140=response.data.ac43Lst[i].aae140;
            collectData[j].data.aaz223=response.data.ac43Lst[i].aaz223;	
            collectData[j].data.ezd001=response.data.ac43Lst[i].ezd001;
            collectData[j].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[j].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[j].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[j].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[j].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[j].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[j].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[j].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[j].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[j].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[j].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[j].data.aae026=response.data.ac43Lst[i].aae026;	
            collectData[j].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[j].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[j].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[j].data.aae017=response.data.ac43Lst[i].aae017;
            collectData[j].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[j].data.eac002=response.data.ac43Lst[i].eac002;	
            collectData[j].data.aaa121=response.data.ac43Lst[i].aaa121;	
            collectData[j].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[j].data.aaz289=response.data.ac43Lst[i].aaz289;
            collectData[j].data.aae079=response.data.ac43Lst[i].aae079;
            var dss=parseFloat(response.data.ac43Lst[i].aae021)+parseFloat(response.data.ac43Lst[i].aae023)+parseFloat(response.data.ac43Lst[i].aae025)+parseFloat(response.data.ac43Lst[i].aae027)+parseFloat(response.data.ac43Lst[i].aae029);
       		collectData[j].data.grje=(Math.round(dss*100))/100;
       		if(response.data.ac43Lst[i].aae140=="13"){
       			 var bzdzhje= parseFloat(response.data.ac43Lst[i].aae058)*parseFloat(bzdzh);
       			 collectData[j].data.bzdje=(Math.round(bzdzhje*100))/100;
       		}else{
       			collectData[j].data.bzdje =0;
       		}
       		j++
  		} 
  		
  		collectStore.removeAll();
  		collectStore.add(collectData);  
  			
	}
 	function billPrintData(){
 		
 	}
function changeToUrl3(value, params, record,rowIndex,colIndex,ds){
		var aab001 = value;
		return "<a href=javascript:loadOrgPage('"+aab001+"')>"+aab001+"</a>";
	}
                                                                                                                                                                                                      
	  	function expExcelData(){                                                                                                                                                                       
                                                                                                                                                                                                      
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	                                                                                                        
		}	   
		
		function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}


