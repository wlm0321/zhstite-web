function clear(){
		odin.reset();
	}
	
function query(){
   var aab301_=document.all.aab301_.value;
   
   var sql1="SELECT id,sbbm,b.aaz001,decode(zszmbm,'2830100','20','2830200','20','2830107','20','2830201','20','2830600','22','2940201','11','2830800','23') aae140,fkssqq,fkssqz,rkjs,ytjs,tfyy,sqtfly,khyhhh,khyh,yhzh,yhkhm,lxr,lxdh,aab301,b.aab001,aab004"+ 
             " FROM tax4108 a,ab01 b,ae10 c WHERE a.sbbm=b.aab030 and b.aaz001=c.aaz001"+
             " AND NOT  EXISTS (SELECT * FROM  AB15 WHERE ID=A.ID) ";
   if(aab301_!=""){
      sql1+=" and C.AAB301="+aab301_;
   }
   odin.loadPageGridWithQueryParams("grid",{querySQL:sql1,sqlType:"SQL"});
}

function compute(){}

function isSelectedOrNot()
	{
		var gridData=Ext.getCmp('grid').store.data;
		var k=0;
		for(var i=0;i<gridData.length;i++)
		{
			if(gridData.itemAt(i).get('grid')==true)
				k++;
		}
		if(k==0)
			return false;
		else 
			return true;
	}


function onSave(){
		document.all.falg.value="1";
		//var store = odin.ext.getCmp('grid').store;
		//odin.getGridJsonData('grid');
		//var isCheck = false;
		//for(i=0;i<store.getCount();i++){
	  	//    var rs = store.getAt(i);
	  	//    document.all.aab001.value = rs.get('aab001');
	  	//    document.all.aab004.value = rs.get('aab004');
		//}
		//	odin.getGridJsonData('grid');
	    //    odin.submit(document.taxterfacle4108Form,saveSuccess,null,null); 
	        
	        
        doRemoveAll();//过滤不选择的
        var k=0;
		var store = odin.ext.getCmp('grid').store;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==1){
		  	    document.all.aab001.value = rs.get('aab001');
		  	    document.all.aab004.value = rs.get('aab004');
		  	    k++;
	  	    }
	  	    
		}
		
		if(k==0){
		      alert('请选择退税记录再保存');
			  return false;
		}else{
		    odin.getGridJsonData("grid");
			odin.submit(document.taxterfacle4108Form,saveSuccess,null,null); 
		}
		
		
	        
}
function saveFail(){
   alert("保存失败！");
}

function saveSuccess(response){
    alert("保存成功！");
	odin.reset();
}

function doRemoveAll(){
	odin.doFilterGridCueData(Ext.getCmp('grid'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
}

function save(){}

