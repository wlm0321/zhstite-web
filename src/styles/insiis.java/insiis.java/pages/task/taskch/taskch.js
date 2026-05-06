function clear(){
		odin.reset();
	}
	
function query(){
    
   var sfzhm=document.all.sfzhm.value;
   
   var sql1="select rownum nump ,rownum nump1 ,rownum nump2 ,20020002 cmd ,a.* from  bx_20002 a where 1=1 "; 
   if(sfzhm!=""){
      sql1+="  and a.aae135= '"+sfzhm+"'"; 
   }
    odin.loadPageGridWithQueryParams("tasktable",{querySQL:sql1,sqlType:"SQL"});
}

function tiaozhuan(nump){
//aac001,eie001,aaz002,aic162,eic071,'材料' onclick='tz("+nump1+")'/>"
return "<input type='button' value='材料' onclick='tz("+nump+")'/>"
}

function tz(nump){
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1); 
	var projid = aa.get("aaz308");
    var rs=window.showModalDialog(contextPath+"/pages/task/tasktodo/taskimg.jsp",projid,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:40");
    
}

 
function compute(){}

function save(){}

