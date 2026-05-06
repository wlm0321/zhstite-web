function clear(){
		odin.reset();
	}
	
function query(){
   var jyhaaa=document.all.jyhaaa.value;
   var qlsxbh=document.all.qlsxbh.value;
   var sql1="select rownum nump  ,a.* from (select a.aaz308, b.aab301,b.aac003,jyh, a.aga001, bz, aae015, a.aaz002 from upload_table a,zy_jy b where nvl(CLZT, 0) = 0 and a.jyh not in ('7103','7105','8008t') and a.aga001 = b.aga001 ";
   if(jyhaaa!=""){
      sql1+=" and jyh='"+jyhaaa+"'";
   }
   if(qlsxbh!=""){
      sql1+=" and aga001= '"+qlsxbh+"'";
   }
    sql1+=" order by aae015 desc) a  ";
   
   odin.loadPageGridWithQueryParams("uploadtable",{querySQL:sql1,sqlType:"SQL"});
}

function opsenoToRollbackUrl(nump){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='上传' onclick='up("+nump+")'/>"
}
function up(nump){
	
	var aa=odin.ext.getCmp('uploadtable').store.data.itemAt(nump-1); 
	uploadjy(aa.get("aaz308"),aa.get("jyh"),upsuccfun,null,null,null);
}

function upsuccfun(response){
	if(response.data.ret<0){
     alert(response.data.msg);
  }else{
     alert("上传成功");
     query();
  }
  
}
 
function compute(){}

function save(){}

