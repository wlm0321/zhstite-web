function clear(){
		odin.reset();
	}
	
function query(){
   var aae152=document.all.aae152.value;
   var aab301=document.all.aab301.value;
   
   var sql1="Select Distinct t.aaz308,t.aae099,t.aae135," +
   			"t.aac003,t.eac101,t.aae135a,t.aac003a," +
   			"t.eac101a,t.aae145,t.aae146,t.aae147,t.aae148,t.aae149,t.aae150,t.aae151,t.aae152,t.aae153 From bx_19002 t,ac01 b,ac20 c,ae10 d " +
   			"where Not exists (Select 1 From  kc01 k Where k.eae009=t.aaz308) " +
   			" And t.aae135a=b.aae135 And b.aac001=c.aac001 and c.aae140 in ('20','25') and c.aaz001=d.aaz001 " ;
   if(aae152!=""){
      sql1+=" and t.aae152="+aae152;
   }
   if(aab301!=""){
      sql1+=" and d.aab301="+aab301;
   }
   sql1+="  order by t.aae152 desc ";
   
   
   odin.loadPageGridWithQueryParams("tasktable",{querySQL:sql1,sqlType:"SQL"});
}



