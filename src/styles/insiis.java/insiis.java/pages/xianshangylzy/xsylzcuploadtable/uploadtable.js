function clear(){
		odin.reset();
	}
	
function query(){
   var aae135=document.all.aae135.value;
   var aac003=document.all.aac003.value;
   var qlsxbh=document.all.qlsxbh.value;
   var sql1="select rownum nump  ,a.* from (select a.aaz308, b.aab301,b.aac003,jyh, a.aga001, bz, aae015, a.aaz002 from upload_table a, (select distinct aga001,aac002,aac003,aab301 from zy_jy) b where nvl(CLZT, 0) = 0 and exists(select 1 from ae02 where aaz002=a.aaz002 and aae016=1) and a.aga001 = b.aga001 and jyh='7105'";
   if(qlsxbh!=""){
      sql1+=" and aga001= '"+qlsxbh+"'";
   }
   if(aae135!=""){
      sql1+=" and aac002='"+aae135+"'";
   }
   if(aac003!=""){
      sql1+=" and aac003='"+aac003+"'";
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

