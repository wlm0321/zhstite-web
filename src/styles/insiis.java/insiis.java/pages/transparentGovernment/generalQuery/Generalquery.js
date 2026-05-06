	function getInfo(record){
		document.all.aac001.value=record.aac001;
		setinfo();
	}
	function setinfo(){
	   var sql=" select projid, b.ayg001, b.ayg007, a.opseno from yg03 a, yg01 b where a.ayg004 = b.ayg004 "+
	   "and a.ayg002 = b.ayg002 and a.projid in (select projid from (select projid, ayg002, max(ayg004) ayg004 "+
	   "from yg03 a group by projid, ayg002) where (ayg002, ayg004) not in (select ayg002, max(ayg004) ayg003 "+
	   "from yg01 group by ayg002))" ;
	   var aac001=document.all.aac001.value;
	   if(aac001!=null &&aac001!=""){
	   	   sql=sql+" and a.aac001="+aac001;
	   	}
	   sql=sql+" order by aac001, ayg009 desc";
	    var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
	   odin.loadPageGridWithQueryParams('list1', params);
		}
	function ywcl(opseno){
		return "<input type='button' value='撤销' onclick='tj("+opseno+")'/>";
	}
	function tj(opseno){
		huitui(opseno,success,null); 
	}
	function success(){
		odin.alert("回退成功!");
		odin.reset();
	}

