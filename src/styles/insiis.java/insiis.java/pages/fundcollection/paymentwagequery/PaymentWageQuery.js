/**
 * 缴费基数申报查询模块
 * @author 周兆巍
 *
 */

    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
	       getOrgInsureInfo(rs);	 
        }
    }
    
    //////////////////////获取特定单位的人员申报信息/////////////////////////////////
    function getOrgInsureInfo(rs){
	    var aaz001 = rs.data.aaz001;	    
		odin.loadPageGridWithQueryParams("queryList",{aaz001:aaz001});	    	
    }
    
    function Query(value, params, record, rowIndex, colIndex, ds){
       var aaz001=record.data.aaz001;
	   if(value!=""&&value!=null){	   	  
	      return "<a href='javascript:openWindow("+aaz001+");'>"+value+"</a>";
	   }   	
    }
    
    //////////////////////打开查询界面//////////////////////////////
	function openWindow(para){
		if(para!=null&&para!=""){
	       	var rs=window.showModalDialog(contextPath+"/pages/fundcollection/paymentwagequery/OpenQueryWindow.jsp?aaz001="+para,null,"help:no;status:no;dialogWidth:35;dialogHeight:28");		
		}
    }
    

