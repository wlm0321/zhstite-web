function clear(){
		odin.reset();
	}
var quertsuss;	 
function query(){
   var qlsxbh=document.all.qlsxbh.value;
   var aaz002=document.all.aaz002.value;
   
   if(qlsxbh==""||qlsxbh==null){
   		alert("查询条件权利事项流水号不能为空");
   		return;
   }
   getaaz308(qlsxbh,aaz002,getaaz308suss,null);
   
   
}
function selePrint(){
	var aaz308=document.all.aaz308.value;
	if(quertsuss==1){
		odin.billPrint("JX0101002A","","aaz308 "+aaz308,true);
    	odin.billPrint("JX1107220B","","aaz308 "+aaz308,true);
	}else{
		alert("请先查询再打印");
	}
}

function getaaz308suss(response){
	var aaz308=response.data;
	document.all.aaz308.value=aaz308;
	if(aaz308==""||aaz308==null){
		alert("该流水号未查询到数据")
		return;
	}
	quertsuss="1";
	taskgrid(aaz308);
	gethy(aaz308,gethysuss,null);
}

function gethysuss(response){
	document.all.pzh.value=response.data.pzh;
	document.all.ccrq.value=response.data.ccrq;
	document.all.xm.value=response.data.xm;
	document.all.sfz.value=response.data.sfz;
	document.all.ylbzh.value=response.data.ylbzh;
	document.all.hjszd.value=response.data.hjszd;
	document.all.hjlx.value=response.data.hjlx;
	document.all.jbylbxlx.value=response.data.jbylbxlx;
	document.all.zcd.value=response.data.zcd;
	document.all.chqssj.value=response.data.chqssj.substring(0,4)+response.data.chqssj.substring(5,7);
	document.all.chjssj.value=response.data.chjssj.substring(0,4)+response.data.chjssj.substring(5,7);
	document.all.sjjfys.value=response.data.sjjfys;
	document.all.gzye.value=response.data.gzye;
	document.all.jgmc.value=response.data.jgmc;
	document.all.dz.value=response.data.dz;
	document.all.xzqhdm.value=response.data.xzqhdm;
	document.all.yzbm.value=response.data.yzbm;
	document.all.lxr.value=response.data.lxr;
	document.all.lxdh.value=response.data.lxdh;
	
}
function taskgrid(aaz308){
	var sql1="select * from YLCHPZQKB where  ";
   
   sql1+=" aaz308= '"+aaz308+"'";
   
   odin.loadPageGridWithQueryParams("tasktable",{querySQL:sql1,sqlType:"SQL"});
}




function save(){
	if(document.all.sfz.value==""){
		alert("没有需要保存的内容")
		return;
	}
	var gridItemStore=Ext.getCmp("tasktable").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
				var timedata=gridItemStore.data.itemAt(i).data.time;
				var numbertime=timedata.substring(1,5)+timedata.substring(6,8)+timedata.substring(10,14)+timedata.substring(15,17);
				
				if(timedata.length!=18){
					alert("第"+(i+1)+"行，起止时间格式不符");
					return;
				}
				if(IsNumeric(numbertime)==false){
			  			alert("第"+(i+1)+"行，起止时间格式不符,格式为'自XXXX年XX月至XXXX年XX月'");
			  			return ;
				} 
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
			j++;
		 		 
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   	document.all.saveData.value=store;	
    odin.submit(UpdatezyylForm1,doSuccess,null)

}


function doSuccess(){
	odin.confirm("保存成功,是否打印医保转移情况表？",doOther,"提示");
	
}

 function doOther(btn)
    {
    		var aaz308=document.all.aaz308.value;
    	if(btn=="ok"){
    		
    		odin.billPrint("JX0101002A","","aaz308 "+aaz308,true);
    		odin.billPrint("JX1107220B","","aaz308 "+aaz308,true);
    		
    	}
        odin.reset();
    }
    
 function doAdd(){
    	var grid=Ext.getCmp('tasktable').store;
		var records = grid.data.length;
		var num=records+1;
		alert(num);
		odin.addGridRowData('tasktable',{xh:num,time:'',ys:'0',wzgzye:'0',yzgzye:'0'});  
				    
    }
 function doCancel(){
    	var grid=Ext.getCmp('tasktable').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('time')!=""||grid.data.itemAt(count-1).get('ys')!=""||
			grid.data.itemAt(count-1).get('wzgzye')!=""||grid.data.itemAt(count-1).get('yzgzye')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
  
    
	showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('tasktable').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	} 
	
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
	
	function compute(){} 
	function changesys(){
		var gridItemStore=Ext.getCmp("tasktable").store;
		var saveData=new Array();
		var j=0;
		var sjjfys=0;
		for(var i=0;i<gridItemStore.data.length;i++){
					var timedata=gridItemStore.data.itemAt(i).data.time;
					var numbertime=timedata.substring(1,5)+timedata.substring(6,8)+timedata.substring(10,14)+timedata.substring(15,17);
					
					if(timedata.length!=18){
						alert("第"+(i+1)+"行，起止时间格式不符");
						return;
					}
					if(IsNumeric(numbertime)==false){
				  			alert("第"+(i+1)+"行，起止时间格式不符,格式为'自XXXX年XX月至XXXX年XX月'");
				  			return ;
					} 
					var qssjnf=timedata.substring(1,5);
					var qssjys=timedata.substring(6,8);
					var jssjnf=timedata.substring(10,14);
					var jssjyf=timedata.substring(15,17);
					var qssj=parseInt(qssjnf)*12+parseInt(qssjys,10)-1;
					var jssj=parseInt(jssjnf)*12+parseInt(jssjyf,10);
					var ys=jssj-qssj;										
					gridItemStore.data.itemAt(i).set("ys",ys);
					if(ys<0){
						alert("开始时间大于结束时间");
						return;
					}
					sjjfys=sjjfys+ys
			 		 
		}
		document.all.sjjfys.value=sjjfys;
		
	
	}   

