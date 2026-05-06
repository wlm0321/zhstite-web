/**
 * 单位后台注销查询
 * @author 周兆巍
 */	

    function query(){ 
	    var jsrq=document.all.jsrq.value;
	    var aae036=document.all.aae036.value;
        var flag=document.all.flag.value;
	    odin.loadPageGridWithQueryParams("queryList",{jsrq:jsrq,aae036:aae036,flag:flag});    	 	
    }	
    function compute(){}
    
    function save(){}	
    
    function clear(){
    	odin.reset();
    }
    
    //////////////////////改变状态的显示方式//////////////////////////
    function changeZt(value, params, record, rowIndex, colIndex, ds){
		if(value == "1"){
			return "正常";
		}else if (value == "2"){			
			return "停业";
		}else if (value == "3"){			
			return "待注销";
		}else if (value == "4"){			
			return "注销";
		}else{			
			return "非正常";
		}          	
    }

    //////////////////////改变处理标记的显示方式//////////////////////////
    function changeFlag(value, params, record, rowIndex, colIndex, ds){
		if(value == "1"){
		    return "已处理";
		}else{			
			return "未处理";
		}          	
    } 
    
    //////////////////时间的输入法控制/////////////////////
    function doChangeDate(obj){	
		var date;
		if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
		}else{
			date = Date.parseDate(obj.value,'Y-m-d');
		}
		obj.value = date.format('Y-m-d'); 
    }      	

