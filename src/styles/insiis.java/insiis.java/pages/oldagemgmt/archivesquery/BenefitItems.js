var aac001;

function display(oldLst,ryid){
	var temp = Date.addMonthYM(SysParam.pjym,1);
	aac001 = ryid;
	var onData = new Array();
	var stopData = new Array();
	var bfData = new Array();
  	var griddataStore=Ext.getCmp("project").store;

	var j=0;
	var k=0;
	var m=0;

  	for(var i=0;i<oldLst.length;i++){
  		if(oldLst[i].flag=='0'){
  			if(oldLst[i].aae042==null || oldLst[i].aae042=="" ||oldLst[i].aae042==0){
 				onData[k]=new Ext.data.Record({});
 				onData[k].data.aaa036=oldLst[i].aaa036;
 				onData[k].data.aaa037=oldLst[i].aaa037;
 				onData[k].data.eae005=oldLst[i].eae005;
 				onData[k].data.aae041=oldLst[i].aae041;
 				onData[k].data.aae019=oldLst[i].aae019;
 				onData[k].data.aae013=oldLst[i].aae013;
 				onData[k].data.aae042="";
 				onData[k].data.hz="在发";
 				k++;
 			}else{
 				var aae042=oldLst[i].aae042;
 				if(parseInt(temp) > parseInt(aae042)){
 					stopData[j]=new Ext.data.Record({});
 					stopData[j].data.aaa036=oldLst[i].aaa036;
 					stopData[j].data.aaa037=oldLst[i].aaa037;
 					stopData[j].data.eae005=oldLst[i].eae005;
 					stopData[j].data.aae041=oldLst[i].aae041;
 					stopData[j].data.aae019=oldLst[i].aae019;
 					stopData[j].data.aae042=oldLst[i].aae042;
 					stopData[j].data.aae013=oldLst[i].aae013;
 					stopData[j].data.hz="停发";
 					j++;
 				}else{
 					onData[k]=new Ext.data.Record({});
 					onData[k].data.aaa036=oldLst[i].aaa036;
 					onData[k].data.aaa037=oldLst[i].aaa037;
 					onData[k].data.eae005=oldLst[i].eae005;
 					onData[k].data.aae041=oldLst[i].aae041;
 					onData[k].data.aae019=oldLst[i].aae019;
 					onData[k].data.aae042=oldLst[i].aae042;
 					onData[k].data.aae013=oldLst[i].aae013;
 					onData[k].data.hz="在发";
 					k++;
 				}
 			}				
  		}else{
  			bfData[m]=new Ext.data.Record({});
 			bfData[m].data.aaa036=oldLst[i].aaa036;
 			bfData[m].data.aaa037=oldLst[i].aaa037;
 			bfData[m].data.eae005=oldLst[i].eae005;
 			bfData[m].data.aae041=oldLst[i].aae041;
 			bfData[m].data.aae019=oldLst[i].aae019;
 			bfData[m].data.aae042=oldLst[i].aae042;
 			bfData[m].data.aae013=oldLst[i].aae013;
 			bfData[m].data.hz="本月补发";
  			m++;
  		}
  	}

	griddataStore.removeAll();
  	griddataStore.add(onData);
  	griddataStore.add(stopData);
  	griddataStore.add(bfData);
}

/*
function display(oldLst){
	
	var temp = Date.addMonthYM(SysParam.pjym,1);
	
  	var griddataStore=Ext.getCmp("project").store;
  	var gridData=new Array();
  	for(var i=0;i<oldLst.length;i++){
  		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.aaa036=oldLst[i].aaa036;
 		gridData[i].data.aaa037=oldLst[i].aaa037;
 		gridData[i].data.eae005=oldLst[i].eae005;
 		
 		gridData[i].data.aae041=oldLst[i].aae041;
 		if(oldLst[i].aae042==null || oldLst[i].aae042=="" ||oldLst[i].aae042==0){
 			gridData[i].data.aae042="";
 			gridData[i].data.hz="在发";
 		}else{
 			gridData[i].data.aae042=oldLst[i].aae042;
 			var aae042=oldLst[i].aae042;
 			if(parseInt(temp) > parseInt(aae042)){
 				gridData[i].data.hz="停发";
 			}else{
 				gridData[i].data.hz="在发";
 			}
 		}
 		gridData[i].data.aae019=oldLst[i].aae019;  			
  	}

	griddataStore.removeAll();
  	griddataStore.add(gridData);
}
*/

function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
function print (){	
	var aae002=Date.addMonthYM(SysParam.pjym,1);
	if(confirm("是否打印“工资明细单”")){				
		odin.reportPrint("JX02020021","Q001"," RYID "+aac001+" YWQ "+aae002);		
	} 
}	





