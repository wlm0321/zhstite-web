
var yongduka;

/*
 * 人员输入框
 */
function checkRetrieAdminAudit(response){
	
   yongduka=response.yongduka;
	if(yongduka=='0'){
	    alert("确定不用读卡？");
	    }
    	odin.ext.getCmp('grid1List').store.removeAll();
    	document.all.aac001.value=response.aac001;
        document.all.aac003.value=response.aac003;
        document.all.eac001.value=response.eac001;
        //document.all.eae020.value=response.eae020;
        odin.setSelectValue('eae020',response.eae020);
        document.all.aac004.value=response.aac004;
        document.all.eac001.value=response.eac001;
        document.all.aae135.value=response.aae135;  
        queryInfo();
      
}   

/**
 * 清空 
 */
function qingKong(){
	odin.reset();
}

/**
 * 时间控制 
 */
function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			time(obj);		
		}
}
function time(obj){	 
	    var start1=document.all.aae030.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae030.value="";
       	}
	   var startDate=document.all.aae030.value;
	   var date=SysParam.sysdate;
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			alert("不能大于今天!");
			document.all.aae030.value=sysdate;			
		}	
	 var year=document.all.aae030.value.substring(0,4);
	 var m=Number(document.all.aae030.value.substr(5,2));
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");				   	 
}

/**
 * 点击查询
 */

function queryInfo(){
	 var  ake010beg= document.all.aae030.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "") ;
     var  ake010end= document.all.aae031.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "") ;
     var  aac001=document.all.aac001.value;
     var  aka078=document.all.aka078.value;
     var  aae013=document.all.aae013.value;
     var  aae145=document.all.aae145.value;
     var  eae020=document.all.eae020.value;
     var  demand="select k.aka077,d.aaz308,k.eae020,d.aae013,decode(d.aae013,0,'未打印',1,'打印','') flag," +
     		" k.aaz216,k.aae283,a.aac003,a.eac001,a.aae135,to_char(k.akc194,'YYYY-MM-dd hh24:mi:ss' ) akc194," +
     		" k.aae030,k.aae031,k.akc264,k.elc007,k.ake029,k.ekb066,k.ekb065,b.aka078,b.aae145 " +
     		" from ac01 a,kc29 b,kc25 k,dybz d " +
     		" where k.aaz308=d.aaz308 and k.aac001=a.aac001 and k.aaz217=b.aaz217 and k.aka030=1 " +
     		"	and b.eaz002=1 and b.aae016 in(0,1)  and k.aae140 in('20','27','29','25') "
     if(ake010beg!=""&&ake010beg!=null){
     	demand=demand+" and k.ake010>= "+ake010beg;
     }
     if(ake010end!=""&&ake010end!=null){
     	demand=demand+" and k.ake010<= "+ake010end;
     }
     if(aac001!=""&&aac001!=null){
     	demand=demand+" and d.aac001="+aac001;
     }
     if(aka078!=""&&aka078!=null){
     	demand=demand+" and b.aka078="+aka078;
     }
     if(aae145!=""&&aae145!=null){
     	demand=demand+" and b.aae145= "+aae145;
     }
     if(aae013!=""&&aae013!=null){
     	demand=demand+" and d.aae013= "+aae013;
     }
     if(eae020!=""&&eae020!=null){
     	demand=demand+" and k.eae020= '"+eae020+"' ";
     }
     
     demand=demand+" order by k.ake010 ";

      var params = {};
	  params.querySQL = demand;
	  params.sqlType = "SQL";
      odin.loadPageGridWithQueryParams('grid1List', params);
      
}


/**
 * 单元格 连接
 */
function costList(costlist,params,record,rowIndex){
	
	    var aae013=record.data.aae013;
	   	var aae283=record.data.aae283;
		var aaz216=record.data.aaz216;
		var eae020=record.data.eae020;
		var aka078=record.data.aka078;
		var aaz308=record.data.aaz308;
		document.all.aae283.value=record.data.aae283;
		document.all.aaz216.value=record.data.aaz216;
		//document.all.eae020.value=record.data.eae020;
		odin.setSelectValue('eae020',record.data.eae020);
		document.all.aka078.value=record.data.aka078;
		document.all.aaz308.value=record.data.aaz308;
		   return	"<a href='javascript:showDetail1("+aaz308+","+aae013+","+aaz216+"," +aka078+","+eae020+","+aae283+")'>"+'拨付单'+"</a>";						
		  
}


function showDetail1(aaz308,aae013,aaz216 ,aka078,eae020,aae283){
	
	  if(aae013=='1'&&aae013!=null){
			alert("此数据不能再次打印 请业务确认");
			 queryInfo();			
	   }else{	     	 		
  		odin.billPrint("JX03010008","","aaz216 "+aaz216 + " JSCXH "+aae283,true);
  		var AllocateDTO = {};
			AllocateDTO.aka078 = aka078;
			AllocateDTO.aaz216 = aaz216;
			AllocateDTO.aae283 = aae283;
			AllocateDTO.aaz308 = aaz308;
	    updateprint(AllocateDTO,doupdateSuccess,null);
	  }
  	
  		
}
function doupdateSuccess(){
   queryInfo();
}

/**
 * 保存 
 */
function printInfo(){

	var store = odin.ext.getCmp('grid1List').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{
		odin.getCheckGridToJsonData("grid1List");
        odin.submit(document.FeeForServicePrintForm,doSuccess,null);
	   } 
}

function doSuccess(){
	alert("更新打印状态成功");
	queryInfo();
}




