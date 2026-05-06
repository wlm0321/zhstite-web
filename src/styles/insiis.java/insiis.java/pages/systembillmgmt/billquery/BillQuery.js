/**
 * 单子查询模块
 * @author 周兆巍
 *
 */

    function query(){
	    var billstyle=document.all.billstyle.value;
	    var xtbeg=document.all.xtbeg.value;
        var xtend=document.all.xtend.value;
	    var billflag=document.all.billflag.value;
		odin.loadPageGridWithQueryParams("queryList",{billstyle:billstyle,xtbeg:xtbeg,xtend:xtend,billflag:billflag});   	
    }
    
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var moduleid=record.data.moduleid;
       var billstyle = record.data.billstyle;
	   return "<a href='javascript:openWindow("+moduleid+","+billstyle+");'>详细明细</a>"; 
	}
	
	
	////////////////////打开单子信息////////////////////
	function openWindow(moduleid,billstyle){
	    if(moduleid!=null&&moduleid!=""){
         	var tabs=top.main.tabs;
	        var aid="2aa033d9a6ed7f021497f66d4ea45b3a";  	   
	        var tab=tabs.getItem(aid);
	        if (tab){tabs.remove(tab);}
            odin.loadPageInTab("2aa033d9a6ed7f021497f66d4ea45b3a","/pages/systembillmgmt/billrefer/OpenBillReferAction.do?moduleid="+moduleid+"&&billstyle="+billstyle+"",false,"");
        }
	}
	

