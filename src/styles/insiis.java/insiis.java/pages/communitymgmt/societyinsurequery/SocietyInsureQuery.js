/**
 * 社会保险在职信息查询模块
 * @author 周兆巍
 */

    //////////////////根据变动类型过滤变动原因////////////////////
	function filterEaz076(){
	   var eab009=document.all.eab009.value;
	   odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
	} 
	
	///////////////////获取社会保险在职信息查询//////////////////////
	function getSocietyInsure(){
		var eab009=document.all.eab009.value;
    	var eaz076=document.all.eaz076.value;
    	var aac031=document.all.aac031.value;   
    	if(eab009==""){
    		alert("请选择街道");
    		return false;
    	}
    	if(eaz076==""){
    		alert("请选择社区");
    		return false;
    	}
	    odin.loadPageGridWithQueryParams("queryList",{eaz076:eaz076,aac031:aac031});	 
	}
	
	///////////////////////获取人员的险种信息///////////////////////////
	function getPersonInsure(grid,rowIndex,e){
        var rowData = grid.store.getAt(rowIndex);
        var aac001 = rowData.get('aac001');
        if(aac001!=""){
        	getPersonnelInsuranceInfo(aac001,getPersonnelInsuranceInfoSuccess,null,true,true);
        }	
	}
	//////////////////////获取险种回调成功///////////////////////////////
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
  		    ab02Data[i].data.eac070=response.data[i].eac070;
  			ab02Data[i].data.aac008=response.data[i].aac008;
  			ab02Data[i].data.aac031=response.data[i].aac031;
  			ab02Data[i].data.aae200=response.data[i].aae200;
  			ab02Data[i].data.aae003=response.data[i].aae003;
  			ab02Data[i].data.aae044=response.data[i].aae044;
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

	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aac001+");'>"+value+"</a>";
	   }   
	}
	///////////////////打开人员综合查询////////////////////////////// 
	function openWindow(aac001){
	    var tabs=top.main.tabs;
	    var aid="4028c7be16f518780116f51fe87f0006";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}		
		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}

	//////////////////变动信息超连接//////////////////////////
	var eab001=null;
	function changeToUrl2(value, params, record,rowIndex,colIndex,ds){
       eab001=record.data.eab001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow2();'>"+value+"</a>";
	   }   		
	}	
	///////////////////打开单位综合查询////////////////////////////// 
	function openWindow2(){
        if(eab001!=null&&eab001!=""){
       	var tabs=top.main.tabs;
	    var aid="737cbc96cc4e0051161145b2bf0b6fa5";  	   
	    var tab=tabs.getItem(aid);
	    if (tab){tabs.remove(tab);}
           odin.loadPageInTab("737cbc96cc4e0051161145b2bf0b6fa5","/pages/organizationmgmt/archivequery/OpenArchiveQueryAction.do?orgid="+eab001+"",false,"");
        } 
	} 		
	  

